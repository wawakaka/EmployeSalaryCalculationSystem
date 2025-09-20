package io.github.wawakaka.usecase

import io.github.wawakaka.data.DailySalaryRepository
import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.AttendanceStatus
import io.github.wawakaka.entity.Employee

/**
 * Use case to calculate the monthly salary of an employee based on their attendance records and daily salary.
 * */
class CalculateEmployeeSalaryUseCase(
    private val employeeRepository: EmployeeRepository,
    private val getAttendanceUseCase: GetAttendanceUseCase,
    private val dailySalaryRepository: DailySalaryRepository
) : UseCase<CalculateEmployeeSalaryUseCase.Input, CalculateEmployeeSalaryUseCase.Output> {

    override fun execute(input: Input): Output {
        // Get employee details
        val employee = employeeRepository.getEmployee(input.uuid).let {
            when (it) {
                null -> return Output.Failure(NoSuchElementException("Employee with UUID ${input.uuid} not found"))
                else -> it
            }
        }

        // Get daily salary for the employee
        val dailySalary = dailySalaryRepository.getDailySalary(employee.level, employee.position).let {
            when (it) {
                null -> return Output.Failure(NoSuchElementException("Daily salary for level ${employee.level} and position ${employee.position} not found"))
                else -> (it.base + it.bonus - it.deductions)
            }
        }

        // Get attendance records for the employee
        val attendanceList =
            getAttendanceUseCase.execute(GetAttendanceUseCase.Input(input.uuid)).let { attendanceResult ->
                when (attendanceResult) {
                    is GetAttendanceUseCase.Output.Failure -> return Output.Failure(attendanceResult.error)
                    is GetAttendanceUseCase.Output.Success -> attendanceResult.list
                }
            }

        // Count attendance types
        val presentCount =
            attendanceList.count {
                it.employeeUuid == employee.uuid && it.status in listOf(
                    AttendanceStatus.PRESENT,
                    AttendanceStatus.PAID_LEAVE
                )
            }

        // Calculate total salary
        val monthlySalary = (presentCount * dailySalary)

        return Output.Success(employee = employee, salary = monthlySalary)
    }

    // Input data class containing the UUID of the employee to be fetched
    data class Input(
        val uuid: String
    )

    // Output sealed interface representing the result of the use case execution
    sealed interface Output {
        data class Success(val employee: Employee, val salary: Int) : Output
        data class Failure(val error: Throwable) : Output
    }
}
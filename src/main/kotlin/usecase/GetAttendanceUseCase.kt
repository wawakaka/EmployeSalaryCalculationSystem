package io.github.wawakaka.usecase

import io.github.wawakaka.data.AttendanceRepository
import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.Attendance

/**
 * Use case to get attendance records for a specific employee by their UUID.
 * */
class GetAttendanceUseCase(
    private val attendanceRepository: AttendanceRepository,
    private val employeeRepository: EmployeeRepository
) :
    UseCase<GetAttendanceUseCase.Input, GetAttendanceUseCase.Output> {

    override fun execute(input: Input): Output {
        // In a real application, this would fetch data from a database or external service.
        // Here, we return mock attendance data for demonstration purposes.
        val employee = employeeRepository.getEmployee(input.uuid)
            ?: return Output.Failure(NoSuchElementException("Employee with UUID ${input.uuid} not found"))

        // Get attendance records for the employee
        val attendances =
            attendanceRepository.getAttendanceRecords().filter { it.employeeUuid == employee.uuid }
        // Return attendance records
        return Output.Success(attendances)
    }

    // Input data class containing the UUID of the employee whose attendance is to be fetched
    data class Input(
        val uuid: String
    )

    // Output sealed interface representing the result of the use case execution
    sealed interface Output {
        data class Success(val list: List<Attendance>) :
            Output

        data class Failure(val error: Throwable) :
            Output
    }
}
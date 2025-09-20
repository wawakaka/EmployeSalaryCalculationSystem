package io.github.wawakaka.usecase

import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.Employee

/**
 * Use case to get all employees.
 */
class GetAllEmployeesUseCase(
    private val employeeRepository: EmployeeRepository
) : UseCase<GetAllEmployeesUseCase.Input, GetAllEmployeesUseCase.Output> {

    override fun execute(input: Input): Output {
        return try {
            val employees = employeeRepository.getEmployeeList()
            Output.Success(employees)
        } catch (t: Throwable) {
            Output.Failure(t)
        }
    }

    // No parameters needed for this use case
    object Input

    // Output sealed interface representing the result of the use case execution
    sealed interface Output {
        data class Success(val list: List<Employee>) : Output
        data class Failure(val error: Throwable) : Output
    }
}
package io.github.wawakaka.usecase

import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.EmployeeStatus

/**
 * Use case to get all employee statuses.
 */
class GetEmployeeStatusListUseCase(
    private val employeeRepository: EmployeeRepository
) : UseCase<GetEmployeeStatusListUseCase.Input, GetEmployeeStatusListUseCase.Output> {

    override fun execute(input: Input): Output {
        return try {
            val statuses = employeeRepository.getEmployeeStatusList().sortedBy { it.name }
            Output.Success(statuses)
        } catch (t: Throwable) {
            Output.Failure(t)
        }
    }

    // No parameters needed for this use case
    object Input

    // Output sealed interface representing the result of the use case execution
    sealed interface Output {
        data class Success(val list: List<EmployeeStatus>) :
            Output

        data class Failure(val error: Throwable) : Output
    }
}
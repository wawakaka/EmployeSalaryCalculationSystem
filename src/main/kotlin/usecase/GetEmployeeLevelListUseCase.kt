package io.github.wawakaka.usecase

import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.EmployeeLevel

/**
 * Use case to get all employee levels.
 */
class GetEmployeeLevelListUseCase(
    private val employeeRepository: EmployeeRepository
) : UseCase<GetEmployeeLevelListUseCase.Input, GetEmployeeLevelListUseCase.Output> {

    override fun execute(input: Input): Output {
        return try {
            val levels = employeeRepository.getEmployeeLevelList().sortedBy { it.name }
            Output.Success(levels)
        } catch (t: Throwable) {
            Output.Failure(t)
        }
    }

    // No parameters needed for this use case
    object Input

    // Output sealed interface representing the result of the use case execution
    sealed interface Output {
        data class Success(val list: List<EmployeeLevel>) : Output
        data class Failure(val error: Throwable) : Output
    }
}
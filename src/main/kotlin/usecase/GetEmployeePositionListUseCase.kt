package io.github.wawakaka.usecase

import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.EmployeePosition

/**
 * Use case to get all employee positions.
 */
class GetEmployeePositionListUseCase(
    private val employeeRepository: EmployeeRepository
) : UseCase<GetEmployeePositionListUseCase.Input, GetEmployeePositionListUseCase.Output> {

    override fun execute(input: Input): Output {
        return try {
            val positions = employeeRepository.getEmployeePositionList().sortedBy { it.name }
            Output.Success(positions)
        } catch (t: Throwable) {
            Output.Failure(t)
        }
    }

    // No parameters needed for this use case
    object Input

    // Output sealed interface representing the result of the use case execution
    sealed interface Output {
        data class Success(val list: List<EmployeePosition>) : Output
        data class Failure(val error: Throwable) : Output
    }
}
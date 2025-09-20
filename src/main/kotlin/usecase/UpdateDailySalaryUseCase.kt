package io.github.wawakaka.usecase

import io.github.wawakaka.data.DailySalaryRepository
import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.DailySalary
import io.github.wawakaka.entity.EmployeeLevel
import io.github.wawakaka.entity.EmployeePosition

/**
 * Use case to add a new DailySalary and ensure its taxonomy (status, level, position)
 * is stored in the EmployeeRepository.
 */
class UpdateDailySalaryUseCase(
    private val dailySalaryRepository: DailySalaryRepository,
    private val employeeRepository: EmployeeRepository
) : UseCase<UpdateDailySalaryUseCase.Input, UpdateDailySalaryUseCase.Output> {

    override fun execute(input: Input): Output {
        // Validate numeric fields
        if (input.base < 0) return Output.Failure(IllegalArgumentException("base cannot be negative"))
        if (input.bonus < 0) return Output.Failure(IllegalArgumentException("bonus cannot be negative"))
        if (input.deductions < 0) return Output.Failure(IllegalArgumentException("deductions cannot be negative"))

        // Validate taxonomy names (defensive checks)
        if (input.level.name.isBlank()) return Output.Failure(IllegalArgumentException("level name cannot be blank"))
        if (input.position.name.isBlank()) return Output.Failure(IllegalArgumentException("position name cannot be blank"))

        employeeRepository.addEmployeeLevel(input.level)
        employeeRepository.addEmployeePosition(input.position)

        val newDailySalary = DailySalary(
            base = input.base,
            bonus = input.bonus,
            deductions = input.deductions,
            level = input.level,
            position = input.position
        )

        return try {
            dailySalaryRepository.updateDailySalary(newDailySalary)
            Output.Success(
                dailySalary = newDailySalary,
            )
        } catch (t: Throwable) {
            Output.Failure(t)
        }
    }

    data class Input(
        val base: Int,
        val bonus: Int,
        val deductions: Int,
        val level: EmployeeLevel,
        val position: EmployeePosition
    )

    sealed interface Output {

        data class Success(
            val dailySalary: DailySalary,
        ) : Output

        data class Failure(val error: Throwable) : Output
    }
}
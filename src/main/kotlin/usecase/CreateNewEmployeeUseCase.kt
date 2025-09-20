package io.github.wawakaka.usecase

import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.Employee

class CreateNewEmployeeUseCase(
    private val employeeRepository: EmployeeRepository
) : UseCase<CreateNewEmployeeUseCase.Input, CreateNewEmployeeUseCase.Output> {

    override fun execute(input: Input): Output {
        val employee = input.employee

        // Basic validation
        if (employee.name.isBlank()) {
            return Output.Failure(IllegalArgumentException("Employee name cannot be blank"))
        }
        if (employee.age <= 0) {
            return Output.Failure(IllegalArgumentException("Employee age must be greater than 0"))
        }

        // Uniqueness check by UUID
        val exists = employeeRepository.getEmployeeList().any { it.uuid == employee.uuid }
        if (exists) {
            return Output.Failure(IllegalStateException("Employee with UUID ${employee.uuid} already exists"))
        }

        // Ensure reference data includes these values (idempotent if already present)
        employeeRepository.addEmployeeStatus(employee.status)
        employeeRepository.addEmployeeLevel(employee.level)
        employeeRepository.addEmployeePosition(employee.position)

        // Persist
        employeeRepository.createNewEmployee(employee)

        return Output.Success(employee)
    }

    data class Input(val employee: Employee)

    sealed interface Output {
        data class Success(val employee: Employee) : Output
        data class Failure(val error: Throwable) : Output
    }
}
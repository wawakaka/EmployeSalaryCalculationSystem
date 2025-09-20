package io.github.wawakaka.usecase

import io.github.wawakaka.data.AttendanceRepository
import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.entity.Attendance
import io.github.wawakaka.entity.AttendanceStatus

/**
 * Use case to create or update an attendance record for an employee on a specific date.
 */
class UpdateAttendanceUseCase(
    private val attendanceRepository: AttendanceRepository,
    private val employeeRepository: EmployeeRepository
) : UseCase<UpdateAttendanceUseCase.Input, UpdateAttendanceUseCase.Output> {

    override fun execute(input: Input): Output {
        val uuid = input.employeeUuid.trim()
        val date = input.date.trim()

        if (uuid.isEmpty()) {
            return Output.Failure(IllegalArgumentException("uuid cannot be blank"))
        }
        if (date.isEmpty()) {
            return Output.Failure(IllegalArgumentException("date cannot be blank"))
        }

        // Ensure the employee exists
        val employeeExists = employeeRepository.getEmployeeList().any { it.uuid == uuid }
        if (!employeeExists) {
            return Output.Failure(NoSuchElementException("Employee with UUID $uuid not found"))
        }

        val record = Attendance(employeeUuid = uuid, date = date, status = input.status)

        // Detect whether we are creating a new record or updating an existing one
        val wasExisting = attendanceRepository.getAttendanceRecords()
            .any { it.employeeUuid == uuid && it.date == date }

        // Upsert the attendance record
        attendanceRepository.updateAttendanceRecord(record)

        return Output.Success(record = record, isNew = !wasExisting)
    }

    data class Input(
        val employeeUuid: String,
        val date: String,
        val status: AttendanceStatus
    )

    sealed interface Output {
        data class Success(val record: Attendance, val isNew: Boolean) : Output
        data class Failure(val error: Throwable) : Output
    }
}
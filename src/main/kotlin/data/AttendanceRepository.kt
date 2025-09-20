package io.github.wawakaka.data

import io.github.wawakaka.data.factory.mockRandomAttendance
import io.github.wawakaka.entity.Attendance

/**
 * Repository class to manage attendance records.
 * */
class AttendanceRepository {

    private var attendanceRecords: MutableList<Attendance> = mutableListOf()

    fun getAttendanceRecords(): List<Attendance> {
        // In a real application, this would fetch data from a database or external service.
        if (attendanceRecords.isEmpty()) {
            attendanceRecords.addAll(mockRandomAttendance())
        }
        return attendanceRecords
    }

    // Add or update an attendance record
    fun updateAttendanceRecord(record: Attendance) {
        attendanceRecords.find { it.employeeUuid == record.employeeUuid && it.date == record.date }?.let {
            attendanceRecords.remove(it)
        }
        attendanceRecords.add(record)
    }
}
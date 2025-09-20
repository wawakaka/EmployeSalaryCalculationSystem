package io.github.wawakaka.factory

import io.github.wawakaka.entity.*

// Assumptions:
// - base: monthly base pay units
// - bonus: average monthly variable comp (0 if not typical)
// - deductions: taxes/benefits; generally higher for full-time roles
val mockDailySalaryLists = listOf(
    // Engineers (IC track)
    DailySalary(
        base = 3500,
        bonus = 300,
        deductions = 250,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.JUNIOR,
        position = EmployeePosition.ENGINEER
    ),
    DailySalary(
        base = 4800,
        bonus = 600,
        deductions = 350,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.MID,
        position = EmployeePosition.ENGINEER
    ),
    DailySalary(
        base = 6500,
        bonus = 1200,
        deductions = 450,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.ENGINEER
    ),
    DailySalary(
        base = 8000,
        bonus = 2000,
        deductions = 600,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.LEAD,
        position = EmployeePosition.ENGINEER
    ),

    // Engineer (part-time / contractor)
    DailySalary(
        base = 2800,
        bonus = 200,
        deductions = 150,
        status = EmployeeStatus.PART_TIME,
        level = EmployeeLevel.MID,
        position = EmployeePosition.ENGINEER
    ),
    DailySalary(
        base = 7000,
        bonus = 0,
        deductions = 80,
        status = EmployeeStatus.CONTRACTOR,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.ENGINEER
    ),

    // Managers
    DailySalary(
        base = 7000,
        bonus = 1500,
        deductions = 600,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.MID,
        position = EmployeePosition.MANAGER
    ),
    DailySalary(
        base = 9000,
        bonus = 2500,
        deductions = 750,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.MANAGER
    ),
    DailySalary(
        base = 11000,
        bonus = 4000,
        deductions = 900,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.LEAD,
        position = EmployeePosition.MANAGER
    ),
    DailySalary(
        base = 5000,
        bonus = 800,
        deductions = 400,
        status = EmployeeStatus.PART_TIME,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.MANAGER
    ),

    // Directors
    DailySalary(
        base = 13000,
        bonus = 6000,
        deductions = 1100,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.DIRECTOR
    ),
    DailySalary(
        base = 16000,
        bonus = 9000,
        deductions = 1300,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.LEAD,
        position = EmployeePosition.DIRECTOR
    ),
    DailySalary(
        base = 14000,
        bonus = 0,
        deductions = 100,
        status = EmployeeStatus.CONTRACTOR,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.DIRECTOR
    ), // interim/consulting

    // VP
    DailySalary(
        base = 22000,
        bonus = 15000,
        deductions = 1700,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.LEAD,
        position = EmployeePosition.VP
    ),

    // C-Level
    DailySalary(
        base = 30000,
        bonus = 30000,
        deductions = 2000,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.LEAD,
        position = EmployeePosition.C_LEVEL
    )
)

val mockEmployeeList = listOf(
    Employee(
        uuid = "e1a2b3c4-d5f6-7890-abcd-1234567890ab",
        name = "Alice Johnson",
        age = 28,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.JUNIOR,
        position = EmployeePosition.ENGINEER
    ),
    Employee(
        uuid = "f2b3c4d5-e6f7-8901-bcde-2345678901bc",
        name = "Bob Smith",
        age = 35,
        status = EmployeeStatus.PART_TIME,
        level = EmployeeLevel.MID,
        position = EmployeePosition.MANAGER
    ),
    Employee(
        uuid = "g3c4d5e6-f7g8-9012-cdef-3456789012cd",
        name = "Carol Lee",
        age = 42,
        status = EmployeeStatus.CONTRACTOR,
        level = EmployeeLevel.SENIOR,
        position = EmployeePosition.DIRECTOR
    ),
    Employee(
        uuid = "h4d5e6f7-g8h9-0123-def0-4567890123de",
        name = "David Kim",
        age = 50,
        status = EmployeeStatus.FULL_TIME,
        level = EmployeeLevel.LEAD,
        position = EmployeePosition.C_LEVEL
    )
)

fun mockRandomAttendance(day: Int = 30): List<Attendance> {
    val employeeUuids = listOf(
        mockEmployeeList[0].uuid,
        mockEmployeeList[1].uuid,
        mockEmployeeList[2].uuid,
        mockEmployeeList[3].uuid,
    )
    val mockAttendanceList = mutableListOf<Attendance>()
    for (day in 1..day) {
        val date = "2024-06-%02d".format(day)
        for (uuid in employeeUuids) {
            mockAttendanceList.add(
                Attendance(
                    uuid = uuid,
                    date = date,
                    status = randomAttendanceStatus()
                )
            )
        }
    }
    return mockAttendanceList
}

private fun randomAttendanceStatus(): AttendanceStatus {
    val statuses = AttendanceStatus.values()
    return statuses.random()
}
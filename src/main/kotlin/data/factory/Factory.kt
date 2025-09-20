package io.github.wawakaka.data.factory

import io.github.wawakaka.entity.Attendance
import io.github.wawakaka.entity.AttendanceStatus
import io.github.wawakaka.entity.DailySalary
import io.github.wawakaka.entity.Employee
import io.github.wawakaka.entity.EmployeeLevel
import io.github.wawakaka.entity.EmployeePosition
import io.github.wawakaka.entity.EmployeeStatus

val mockEmployeeStatusList: List<EmployeeStatus> = listOf(
    EmployeeStatus(FULL_TIME),
    EmployeeStatus(PART_TIME),
    EmployeeStatus(CONTRACTOR)
)
val mockEmployeeLevelList: List<EmployeeLevel> = listOf(
    EmployeeLevel(JUNIOR),
    EmployeeLevel(MID),
    EmployeeLevel(SENIOR),
    EmployeeLevel(LEAD)
)
val mockEmployeePositionList: List<EmployeePosition> = listOf(
    EmployeePosition(ENGINEER),
    EmployeePosition(MANAGER),
    EmployeePosition(DIRECTOR),
    EmployeePosition(VP),
    EmployeePosition(C_LEVEL)
)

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
        level = mockEmployeeLevelList[0],
        position = mockEmployeePositionList[0]
    ),
    DailySalary(
        base = 4800,
        bonus = 600,
        deductions = 350,
        level = mockEmployeeLevelList[1],
        position = mockEmployeePositionList[0]
    ),
    DailySalary(
        base = 6500,
        bonus = 1200,
        deductions = 450,
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[0]
    ),
    DailySalary(
        base = 8000,
        bonus = 2000,
        deductions = 600,
        level = mockEmployeeLevelList[3],
        position = mockEmployeePositionList[0]
    ),

    // Engineer (part-time / contractor)  
    DailySalary(
        base = 2800,
        bonus = 200,
        deductions = 150,
        level = mockEmployeeLevelList[1],
        position = mockEmployeePositionList[0]
    ),
    DailySalary(
        base = 7000,
        bonus = 0,
        deductions = 80,
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[0]
    ),

    // Managers
    DailySalary(
        base = 7000,
        bonus = 1500,
        deductions = 600,
        level = mockEmployeeLevelList[1],
        position = mockEmployeePositionList[1]
    ),
    DailySalary(
        base = 9000,
        bonus = 2500,
        deductions = 750,
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[1]
    ),
    DailySalary(
        base = 11000,
        bonus = 4000,
        deductions = 900,
        level = mockEmployeeLevelList[3],
        position = mockEmployeePositionList[1]
    ),
    DailySalary(
        base = 5000,
        bonus = 800,
        deductions = 400,
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[1]
    ),

    // Directors
    DailySalary(
        base = 13000,
        bonus = 6000,
        deductions = 1100,
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[2]
    ),
    DailySalary(
        base = 16000,
        bonus = 9000,
        deductions = 1300,
        level = mockEmployeeLevelList[3],
        position = mockEmployeePositionList[2]
    ),
    DailySalary(
        base = 14000,
        bonus = 0,
        deductions = 100,
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[2]
    ), // interim/consulting

    // VP
    DailySalary(
        base = 22000,
        bonus = 15000,
        deductions = 1700,
        level = mockEmployeeLevelList[3],
        position = mockEmployeePositionList[3]
    ),

    // C-Level
    DailySalary(
        base = 30000,
        bonus = 30000,
        deductions = 2000,
        level = mockEmployeeLevelList[3],
        position = mockEmployeePositionList[4]
    )
)

val mockEmployeeList = listOf(
    Employee(
        uuid = "e1a2b3c4-d5f6-7890-abcd-1234567890ab",
        name = "Alice Johnson",
        age = 28,
        status = mockEmployeeStatusList[0],
        level = mockEmployeeLevelList[0],
        position = mockEmployeePositionList[0]
    ),
    Employee(
        uuid = "f2b3c4d5-e6f7-8901-bcde-2345678901bc",
        name = "Bob Smith",
        age = 35,
        status = mockEmployeeStatusList[1],
        level = mockEmployeeLevelList[1],
        position = mockEmployeePositionList[1]
    ),
    Employee(
        uuid = "g3c4d5e6-f7g8-9012-cdef-3456789012cd",
        name = "Carol Lee",
        age = 42,
        status = mockEmployeeStatusList[2],
        level = mockEmployeeLevelList[2],
        position = mockEmployeePositionList[2]
    ),
    Employee(
        uuid = "h4d5e6f7-g8h9-0123-def0-4567890123de",
        name = "David Kim",
        age = 50,
        status = mockEmployeeStatusList[0],
        level = mockEmployeeLevelList[3],
        position = mockEmployeePositionList[4]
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
                    employeeUuid = uuid,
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
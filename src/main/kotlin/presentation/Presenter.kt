package io.github.wawakaka.presentation

import io.github.wawakaka.entity.AttendanceStatus
import io.github.wawakaka.entity.Employee
import io.github.wawakaka.usecase.CalculateEmployeeSalaryUseCase
import io.github.wawakaka.usecase.CreateNewEmployeeUseCase
import io.github.wawakaka.usecase.GetAllEmployeesUseCase
import io.github.wawakaka.usecase.GetAttendanceUseCase
import io.github.wawakaka.usecase.GetEmployeeLevelListUseCase
import io.github.wawakaka.usecase.GetEmployeePositionListUseCase
import io.github.wawakaka.usecase.GetEmployeeStatusListUseCase
import io.github.wawakaka.usecase.UpdateAttendanceUseCase
import io.github.wawakaka.usecase.UpdateDailySalaryUseCase
import java.util.*

class Presenter(
    private val getAllEmployeesUC: GetAllEmployeesUseCase,
    private val createNewEmployeeUC: CreateNewEmployeeUseCase,
    private val getAttendanceUC: GetAttendanceUseCase,
    private val updateAttendanceUC: UpdateAttendanceUseCase,
    private val calculateEmployeeSalaryUC: CalculateEmployeeSalaryUseCase,
    private val updateDailySalaryUC: UpdateDailySalaryUseCase,
    private val getEmployeeLevelListUC: GetEmployeeLevelListUseCase,
    private val getEmployeePositionListUC: GetEmployeePositionListUseCase,
    private val getEmployeeStatusListUC: GetEmployeeStatusListUseCase,
) {

    fun showMenu() {
        println("Welcome to HR Console")

        loop@ while (true) {
            println()
            println("==== Main Menu ====")
            println("1) List all employees")
            println("2) Create new employee")
            println("3) Get attendance by employee UUID")
            println("4) Update attendance")
            println("5) Calculate monthly salary")
            println("6) Update daily salary")
            println("0) Exit")

            when (prompt("Choose an option").trim()) {
                "1" -> listAllEmployees()
                "2" -> createNewEmployee()
                "3" -> getAttendanceByUUID()
                "4" -> updateAttendance()
                "5" -> calculateMonthlySalary()
                "6" -> updateDailySalary()
                "0" -> {
                    println("Exiting... Goodbye!")
                    break@loop
                }

                else -> println("Invalid option. Please try again.")
            }
        }
    }

    private fun listAllEmployees() {
        try {
            val output = getAllEmployeesUC.execute(GetAllEmployeesUseCase.Input)
            println("Employees:")
            when (output) {
                is GetAllEmployeesUseCase.Output.Success -> {
                    if (output.list.isEmpty()) {
                        println("- No employees found")
                    } else {
                        output.list.forEach { employee ->
                            println("- ${fmtEmployee(employee)}")
                        }
                    }
                }

                is GetAllEmployeesUseCase.Output.Failure -> {
                    println("Error fetching employees: ${output.error.message}")
                }
            }
        } catch (t: Throwable) {
            println("Unexpected error: ${t.message}")
        }
    }

    private fun createNewEmployee() {
        // CreateNewEmployeeUseCase
        val name = promptNonBlank("Employee name")
        val age = promptInt("Employee age")
        val statusList = getEmployeeStatusListUC.execute(GetEmployeeStatusListUseCase.Input).let {
            when (it) {
                is GetEmployeeStatusListUseCase.Output.Failure -> {
                    println("Failed to get employee status list: ${it.error.message}")
                    listOf()
                }

                is GetEmployeeStatusListUseCase.Output.Success -> it.list
            }
        }
        val positionList = getEmployeePositionListUC.execute(GetEmployeePositionListUseCase.Input).let {
            when (it) {
                is GetEmployeePositionListUseCase.Output.Failure -> {
                    println("Failed to get employee position list: ${it.error.message}")
                    listOf()
                }

                is GetEmployeePositionListUseCase.Output.Success -> it.list
            }
        }
        val levelList = getEmployeeLevelListUC.execute(GetEmployeeLevelListUseCase.Input).let {
            when (it) {
                is GetEmployeeLevelListUseCase.Output.Failure -> {
                    println("Failed to get employee level list: ${it.error.message}")
                    listOf()
                }

                is GetEmployeeLevelListUseCase.Output.Success -> it.list
            }
        }
        val status = promptEmployeeStatus(statusList)
        val level = promptEmployeeLevel(levelList)
        val position = promptEmployeePosition(positionList)

        val employee = Employee(
            uuid = UUID.randomUUID().toString(),
            name = name,
            age = age,
            status = status,
            level = level,
            position = position
        )
        try {
            val output = createNewEmployeeUC.execute(
                CreateNewEmployeeUseCase.Input(employee)
            )
            when (output) {
                is CreateNewEmployeeUseCase.Output.Success -> {
                    println("Created employee: ${fmtEmployee(output.employee)}")
                }

                is CreateNewEmployeeUseCase.Output.Failure -> {
                    println("Failed to create employee: ${output.error.message}")
                }
            }
        } catch (t: Throwable) {
            println("Error: ${t.message}")
        }
    }

    private fun getAttendanceByUUID() {
        // GetAttendanceUseCase
        val employeeUuid = promptNonBlank("Employee UUID")
        try {
            val output = getAttendanceUC.execute(
                GetAttendanceUseCase.Input(employeeUuid)
            )
            when (output) {
                is GetAttendanceUseCase.Output.Success -> {
                    println("Attendance records for $employeeUuid:")
                    if (output.list.isEmpty()) {
                        println("- No records")
                    } else {
                        output.list.forEach { rec ->
                            println("- ${rec.date} -> ${rec.status}")
                        }
                    }
                }

                is GetAttendanceUseCase.Output.Failure -> {
                    println("Failed to get attendance: ${output.error.message}")
                }
            }
        } catch (t: Throwable) {
            println("Error: ${t.message}")
        }
    }

    private fun updateAttendance() {
        val uuid = prompt("Enter employee UUID").trim()
        val date = prompt("Enter date (YYYY-MM-DD)").trim()
        val statusInput = prompt("Enter status (ATTENDANCE, LATE, ABSENCE)").trim().uppercase()

        if (uuid.isEmpty() || date.isEmpty() || statusInput.isEmpty()) {
            println("All fields are required. Please try again.")
            return
        }

        val status = try {
            AttendanceStatus.valueOf(statusInput)
        } catch (e: IllegalArgumentException) {
            println("Invalid status. Please enter ATTENDANCE, LATE, or ABSENCE.")
            return
        }

        val input = UpdateAttendanceUseCase.Input(employeeUuid = uuid, date = date, status = status)
        try {
            val output = updateAttendanceUC.execute(input)
            when (output) {
                is UpdateAttendanceUseCase.Output.Success -> {
                    val action = if (output.isNew) "created" else "updated"
                    println("Attendance record $action successfully: Date: ${output.record.date}, Status: ${output.record.status}")
                }

                is UpdateAttendanceUseCase.Output.Failure -> {
                    println("Error updating attendance: ${output.error.message}")
                }
            }
        } catch (t: Throwable) {
            println("Unexpected error: ${t.message}")
        }
    }

    private fun calculateMonthlySalary() {
        val employeeList = getAllEmployeesUC.execute(GetAllEmployeesUseCase.Input).let {
            when (it) {
                is GetAllEmployeesUseCase.Output.Failure -> {
                    println("Failed to get employee list: ${it.error.message}")
                    listOf()
                }

                is GetAllEmployeesUseCase.Output.Success -> it.list
            }
        }

        for (employee in employeeList) {
            val input = CalculateEmployeeSalaryUseCase.Input(uuid = employee.uuid)
            try {
                val output = calculateEmployeeSalaryUC.execute(input)
                when (output) {
                    is CalculateEmployeeSalaryUseCase.Output.Success -> {
                        println("Monthly salary for ${fmtEmployee(output.employee)} is ${output.salary}")
                    }

                    is CalculateEmployeeSalaryUseCase.Output.Failure -> {
                        println("Error calculating salary: ${output.error.message}")
                    }
                }
            } catch (t: Throwable) {
                println("Unexpected error: ${t.message}")
            }
        }
    }

    private fun updateDailySalary() {
        val positionList = getEmployeePositionListUC.execute(GetEmployeePositionListUseCase.Input).let {
            when (it) {
                is GetEmployeePositionListUseCase.Output.Failure -> {
                    println("Failed to get employee position list: ${it.error.message}")
                    listOf()
                }

                is GetEmployeePositionListUseCase.Output.Success -> it.list
            }
        }
        val levelList = getEmployeeLevelListUC.execute(GetEmployeeLevelListUseCase.Input).let {
            when (it) {
                is GetEmployeeLevelListUseCase.Output.Failure -> {
                    println("Failed to get employee level list: ${it.error.message}")
                    listOf()
                }

                is GetEmployeeLevelListUseCase.Output.Success -> it.list
            }
        }
        val level = promptEmployeeLevel(levelList)
        val position = promptEmployeePosition(positionList)
        val baseInput = prompt("Enter base salary").trim()
        val bonusInput = prompt("Enter bonus amount").trim()
        val deductionsInput = prompt("Enter deductions amount").trim()

        if (baseInput.isEmpty() || bonusInput.isEmpty() || deductionsInput.isEmpty()) {
            println("All fields are required. Please try again.")
            return
        }

        val base = baseInput.toIntOrNull()
        val bonus = bonusInput.toIntOrNull()
        val deductions = deductionsInput.toIntOrNull()

        if (base == null || bonus == null || deductions == null) {
            println("Base, bonus, and deductions must be valid integers. Please try again.")
            return
        }

        val input = UpdateDailySalaryUseCase.Input(
            position = position,
            level = level,
            base = base,
            bonus = bonus,
            deductions = deductions
        )
        try {
            val output = updateDailySalaryUC.execute(input)
            when (output) {
                is UpdateDailySalaryUseCase.Output.Success -> {
                    println("Daily salary updated successfully for position $position and level $level.")
                }

                is UpdateDailySalaryUseCase.Output.Failure -> {
                    println("Error updating daily salary: ${output.error.message}")
                }
            }
        } catch (t: Throwable) {
            println("Unexpected error: ${t.message}")
        }
    }

}
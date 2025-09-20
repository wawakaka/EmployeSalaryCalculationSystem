package io.github.wawakaka

import io.github.wawakaka.data.AttendanceRepository
import io.github.wawakaka.data.DailySalaryRepository
import io.github.wawakaka.data.EmployeeRepository
import io.github.wawakaka.presentation.Presenter
import io.github.wawakaka.usecase.CalculateEmployeeSalaryUseCase
import io.github.wawakaka.usecase.CreateNewEmployeeUseCase
import io.github.wawakaka.usecase.GetAllEmployeesUseCase
import io.github.wawakaka.usecase.GetAttendanceUseCase
import io.github.wawakaka.usecase.GetEmployeeLevelListUseCase
import io.github.wawakaka.usecase.GetEmployeePositionListUseCase
import io.github.wawakaka.usecase.GetEmployeeStatusListUseCase
import io.github.wawakaka.usecase.UpdateAttendanceUseCase
import io.github.wawakaka.usecase.UpdateDailySalaryUseCase

fun main() {
    // Data layer
    val attendanceRepository = AttendanceRepository()
    val dailySalaryRepository = DailySalaryRepository()
    val employeeRepository = EmployeeRepository()

    // Domain layer
    val getAllEmployeesUC = GetAllEmployeesUseCase(employeeRepository = employeeRepository)
    val createNewEmployeeUC = CreateNewEmployeeUseCase(employeeRepository = employeeRepository)
    val getAttendanceUC =
        GetAttendanceUseCase(attendanceRepository = attendanceRepository, employeeRepository = employeeRepository)
    val updateAttendanceUC =
        UpdateAttendanceUseCase(attendanceRepository = attendanceRepository, employeeRepository = employeeRepository)
    val calculateEmployeeSalaryUC =
        CalculateEmployeeSalaryUseCase(
            employeeRepository = employeeRepository,
            getAttendanceUseCase = getAttendanceUC,
            dailySalaryRepository = dailySalaryRepository
        )
    val updateDailySalaryUC =
        UpdateDailySalaryUseCase(dailySalaryRepository = dailySalaryRepository, employeeRepository = employeeRepository)
    val getEmployeeLevelListUseCase = GetEmployeeLevelListUseCase(employeeRepository = employeeRepository)
    val getEmployeePositionListUseCase = GetEmployeePositionListUseCase(employeeRepository = employeeRepository)
    val getEmployeeStatusListUseCase = GetEmployeeStatusListUseCase(employeeRepository = employeeRepository)

    // Presentation layer
    val presenter = Presenter(
        getAllEmployeesUC = getAllEmployeesUC,
        createNewEmployeeUC = createNewEmployeeUC,
        getAttendanceUC = getAttendanceUC,
        updateAttendanceUC = updateAttendanceUC,
        calculateEmployeeSalaryUC = calculateEmployeeSalaryUC,
        updateDailySalaryUC = updateDailySalaryUC,
        getEmployeeLevelListUC = getEmployeeLevelListUseCase,
        getEmployeePositionListUC = getEmployeePositionListUseCase,
        getEmployeeStatusListUC = getEmployeeStatusListUseCase,
    )

    // Start the application
    presenter.showMenu()
}
package io.github.wawakaka.data

import io.github.wawakaka.data.factory.mockEmployeeLevelList
import io.github.wawakaka.data.factory.mockEmployeeList
import io.github.wawakaka.data.factory.mockEmployeePositionList
import io.github.wawakaka.data.factory.mockEmployeeStatusList
import io.github.wawakaka.entity.Employee
import io.github.wawakaka.entity.EmployeeLevel
import io.github.wawakaka.entity.EmployeePosition
import io.github.wawakaka.entity.EmployeeStatus

/**
 * Repository class to manage employee records.
 * */
class EmployeeRepository {

    private val employeeList: MutableList<Employee> = mockEmployeeList.toMutableList()
    private val employeeStatusList: MutableSet<EmployeeStatus> = mockEmployeeStatusList.toMutableSet()
    private val employeeLevelList: MutableSet<EmployeeLevel> = mockEmployeeLevelList.toMutableSet()
    private val employeePositionList: MutableSet<EmployeePosition> = mockEmployeePositionList.toMutableSet()

    fun getEmployeeList(): List<Employee> {
        // In a real application, this would fetch data from a database or external service.
        return employeeList
    }

    fun getEmployee(uuid: String): Employee? {
        // In a real application, this would fetch data from a database or external service.
        return employeeList.find { it.uuid == uuid }
    }

    fun createNewEmployee(employee: Employee) {
        employeeList.add(employee)
    }

    fun getEmployeeStatusList(): List<EmployeeStatus> {
        // In a real application, this would fetch data from a database or external service.
        return employeeStatusList.toList()
    }

    // Add a new employee status if it doesn't already exist
    fun addEmployeeStatus(status: EmployeeStatus): Boolean {
        return employeeStatusList.add(status)
    }

    fun getEmployeeLevelList(): List<EmployeeLevel> {
        // In a real application, this would fetch data from a database or external service.
        return employeeLevelList.toList()
    }

    // Add a new employee level if it doesn't already exist
    fun addEmployeeLevel(level: EmployeeLevel): Boolean {
        return employeeLevelList.add(level)
    }

    fun getEmployeePositionList(): List<EmployeePosition> {
        // In a real application, this would fetch data from a database or external service.
        return employeePositionList.toList()
    }

    // Add a new employee position if it doesn't already exist
    fun addEmployeePosition(position: EmployeePosition): Boolean {
        return employeePositionList.add(position)
    }
}
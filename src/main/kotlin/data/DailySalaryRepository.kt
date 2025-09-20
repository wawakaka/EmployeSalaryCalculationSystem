package io.github.wawakaka.data

import io.github.wawakaka.data.factory.mockDailySalaryLists
import io.github.wawakaka.entity.DailySalary
import io.github.wawakaka.entity.EmployeeLevel
import io.github.wawakaka.entity.EmployeePosition

/**
 * Repository class to manage daily salary records.
 * */
class DailySalaryRepository {

    private val dailySalaryList: MutableList<DailySalary> = mockDailySalaryLists.toMutableList()

    fun getDailySalary(level: EmployeeLevel, position: EmployeePosition): DailySalary? {
        // In a real application, this would fetch data from a database or external service.
        return dailySalaryList.find { it.level.name == level.name && it.position.name == position.name }
    }

    fun addDailySalary(dailySalary: DailySalary) {
        dailySalaryList.add(dailySalary)
    }

    fun updateDailySalary(dailySalary: DailySalary) {
        dailySalaryList.find { it.level.name == dailySalary.level.name && it.position.name == dailySalary.position.name }
            ?.let { dailySalaryList.remove(it) }
        dailySalaryList.add(dailySalary)
    }
}
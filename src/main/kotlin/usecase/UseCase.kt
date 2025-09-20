package io.github.wawakaka.usecase

interface UseCase<INPUT, RESULT> {

    fun execute(input: INPUT): RESULT
}
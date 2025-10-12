data class Exercise(val name: String, val calories: Int)

data class Workout(val date: String, val exercises: MutableList<Exercise> = mutableListOf()) {
    fun totalCalories(): Int = exercises.sumOf { it.calories }
}

class FitnessTracker {
    private val workouts = mutableListOf<Workout>()

    fun addWorkout(workout: Workout) {
        workouts.add(workout)
    }

    fun showHistory() {
        workouts.forEach {
            println("🏁 Тренировка ${it.date}: ${it.totalCalories()} ккал")
        }
    }

    fun recommend(): String {
        val avgCalories = workouts.map { it.totalCalories() }.average()
        return if (avgCalories < 300) "Рекомендуется добавить кардио!"
        else "Продолжай в том же духе!"
    }
}

fun main() {
    val tracker = FitnessTracker()

    val workout1 = Workout("2025-10-10")
    workout1.exercises.addAll(listOf(
        Exercise("Отжимания", 100),
        Exercise("Приседания", 150)
    ))

    val workout2 = Workout("2025-10-11")
    workout2.exercises.addAll(listOf(
        Exercise("Бег", 400),
        Exercise("Планка", 100)
    ))

    tracker.addWorkout(workout1)
    tracker.addWorkout(workout2)

    tracker.showHistory()
    println("💡 Рекомендация: ${tracker.recommend()}")
}

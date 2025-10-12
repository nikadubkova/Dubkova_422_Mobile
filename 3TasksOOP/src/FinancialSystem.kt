data class Transaction(val type: String, val amount: Double, val category: String)
data class Budget(val category: String, val limit: Double, var spent: Double = 0.0)

class FinanceManager {
    private val transactions = mutableListOf<Transaction>()
    private val budgets = mutableListOf<Budget>()

    fun addBudget(category: String, limit: Double) {
        budgets.add(Budget(category, limit))
    }

    fun addTransaction(transaction: Transaction) {
        transactions.add(transaction)
        budgets.find { it.category == transaction.category }?.apply {
            if (transaction.type == "расход") {
                spent += transaction.amount
                if (spent > limit) println("⚠️ Превышен лимит по категории $category!")
            }
        }
    }

    fun getBalance(): Double {
        val income = transactions.filter { it.type == "доход" }.sumOf { it.amount }
        val expense = transactions.filter { it.type == "расход" }.sumOf { it.amount }
        return income - expense
    }

    fun showStats() {
        println("📊 Статистика по категориям:")
        budgets.forEach {
            println("${it.category}: потрачено ${it.spent} из ${it.limit}")
        }
    }
}

fun main() {
    val manager = FinanceManager()
    manager.addBudget("Еда", 5000.0)
    manager.addBudget("Развлечения", 2000.0)

    manager.addTransaction(Transaction("доход", 10000.0, "Зарплата"))
    manager.addTransaction(Transaction("расход", 1500.0, "Еда"))
    manager.addTransaction(Transaction("расход", 2500.0, "Развлечения"))
    manager.addTransaction(Transaction("расход", 4000.0, "Еда")) // превышение лимита

    println("💵 Баланс: ${manager.getBalance()}")
    manager.showStats()
}

class Cliente(
    val id: Int,
    val nome: String,
    var saldo: Double
) {

    fun adicionarSaldo(valor: Double) {
        if (valor > 0) {
            saldo += valor
            println("Saldo atualizado: R$ $saldo")
        } else {
            println("Valor inválido para adicionar saldo.")
        }
    }
}
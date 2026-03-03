class Produto(
    val id: Int,
    val nome: String,
    val preco: Double,
    var estoque: Int
) {

    fun exibirDetalhes() {
        println("ID: $id")
        println("Nome: $nome")
        println("Preço: R$ $preco")
        println("Estoque disponível: $estoque")
        println("---------------------------")
    }
}
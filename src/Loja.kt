class Loja(
    private val produtosDisponiveis: List<Produto>
) {

    fun listarProdutos() {
        println("Produtos disponíveis:")
        for (produto in produtosDisponiveis) {
            produto.exibirDetalhes()
        }
    }

    fun finalizarCompra(cliente: Cliente, carrinho: CarrinhoDeCompras) {
        val total = carrinho.calcularTotal()

        if (total == 0.0) {
            println("Carrinho vazio.")
            return
        }

        if (cliente.saldo < total) {
            println("Saldo insuficiente.")
            return
        }

        for (item in carrinho.trazerItens()) {
            if (item.quantidade > item.produto.estoque) {
                println("Estoque insuficiente para o produto ${item.produto.nome}.")
                return
            }
        }

        cliente.saldo -= total

        for (item in carrinho.trazerItens()) {
            item.produto.estoque -= item.quantidade
        }

        carrinho.limparCarrinho()

        println("Compra realizada com sucesso.")
        println("Saldo restante: R$ ${cliente.saldo}")
    }
}
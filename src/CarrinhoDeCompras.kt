class CarrinhoDeCompras {

    private val itens = mutableListOf<ItemCarrinho>()

    fun adicionarProduto(produto: Produto, quantidade: Int) {
        if (quantidade <= 0) {
            println("Quantidade inválida.")
            return
        }

        if (quantidade > produto.estoque) {
            println("Estoque insuficiente para o produto ${produto.nome}.")
            return
        }

        val itemExistente = itens.find { it.produto.id == produto.id }

        if (itemExistente != null) {
            if (itemExistente.quantidade + quantidade <= produto.estoque) {
                itemExistente.quantidade += quantidade
            } else {
                println("Estoque insuficiente para adicionar mais unidades.")
            }
        } else {
            itens.add(ItemCarrinho(produto, quantidade))
        }
    }

    fun removerProduto(produto: Produto) {
        itens.removeIf { it.produto.id == produto.id }
    }

    fun exibirCarrinho() {
        if (itens.isEmpty()) {
            println("Carrinho vazio.")
            return
        }

        println("Itens no carrinho:")
        for (item in itens) {
            println("${item.produto.nome} - Quantidade: ${item.quantidade} - Subtotal: R$ ${item.quantidade * item.produto.preco}")
        }
        println("Total: R$ ${calcularTotal()}")
        println("---------------------------")
    }

    fun calcularTotal(): Double {
        return itens.sumOf { it.produto.preco * it.quantidade }
    }

    fun trazerItens(): List<ItemCarrinho> {
        return itens
    }

    fun limparCarrinho() {
        itens.clear()
    }
}
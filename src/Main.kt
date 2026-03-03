fun main() {

    val produto1 = Produto(1, "Iphone 17 Pro Max", 11000.0, 5)
    val produto2 = Produto(2, "Iphone 17 Pro", 7000.0, 10)
    val produto3 = Produto(3, "Iphone 17", 5000.0, 5)
    val produto4 = Produto(4, "Nokia Tijolão", 100.0, 500)

    val cliente = Cliente(1, "Carlos", 5000.0)

    val carrinho = CarrinhoDeCompras()
    val loja = Loja(listOf(produto1, produto2, produto3, produto4))

    loja.listarProdutos()

    carrinho.adicionarProduto(produto1, 2)
    carrinho.adicionarProduto(produto2, 10)
    carrinho.adicionarProduto(produto3, 3)
    carrinho.adicionarProduto(produto4, 200)


    carrinho.exibirCarrinho()

    loja.finalizarCompra(cliente, carrinho)

    loja.listarProdutos()
}
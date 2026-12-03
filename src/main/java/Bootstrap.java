public class Bootstrap {

    public static void main(String[] args) {

        Produto produto = new Produto("Notebook Gamer", 4999.90);

        Usuario usuario = new Usuario("Maria Luisa", "123.456.789-00");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        produto.addListener(usuario);
        produto.addListener(logistica);
        produto.addListener(recomendacao);

        System.out.println("== Produto disponivel ==");
        produto.produtoDisponivel("https://loja-exemplo.com/notebook");

        System.out.println();
        System.out.println("== Produto em promocao ==");
        produto.produtoPromocao("https://loja-exemplo.com/notebook", "NOTE10");

        System.out.println();
        System.out.println("== Usuario removido da lista de alertas ==");
        produto.removeListener(usuario);
        produto.produtoDisponivel("https://outra-loja.com/notebook");
    }
}

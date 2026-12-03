public class AgenteLogistica extends ListenerAdapter {

    public AgenteLogistica() {
    }
    
    @Override
    public void notificaDisponivel(ProdutoEvent p) {
        System.out.println("[Logistica] Produto '" + p.getProduto().getNome()
                + "' disponivel em " + p.getLink()
                + ". Calculando a melhor opcao de entrega por regiao.");
    }
}

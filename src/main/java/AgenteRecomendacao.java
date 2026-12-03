public class AgenteRecomendacao extends ListenerAdapter{

    public AgenteRecomendacao() {
    }
    
    @Override
    public void notificaPromocao(PromocaoEvent p) {
        System.out.println("[Recomendacao] Promocao do produto '" + p.getProduto().getNome()
                + "' (codigo " + p.getCodigo()
                + "). Atualizando a lista de produtos recomendados.");
    }
}

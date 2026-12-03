public class Usuario implements Listener {
    private String nome;
    private String cpf;
    
    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
    public void notificaPromocao(PromocaoEvent p) {
        System.out.println("[Usuario " + nome + "] Produto '" + p.getProduto().getNome()
                + "' em promocao! Link: " + p.getLink()
                + " | Codigo promocional: " + p.getCodigo());
    }

    @Override
    public void notificaDisponivel(ProdutoEvent p) {
        System.out.println("[Usuario " + nome + "] Produto '" + p.getProduto().getNome()
                + "' esta disponivel! Link: " + p.getLink());
    }

}

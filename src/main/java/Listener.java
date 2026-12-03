public interface Listener {
    
    void notificaPromocao(PromocaoEvent p);

    void notificaDisponivel(ProdutoEvent p);
}
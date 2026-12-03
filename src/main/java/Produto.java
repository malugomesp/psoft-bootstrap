import java.util.*;

public class Produto {

    private String nome;
    private double preco;
    private List<Listener> listeners;

    public Produto(String nome, double preco) {
        this.listeners = new ArrayList<Listener>();
        this.nome = nome;
        this.preco = preco;
    }

    public void addListener(Listener l) {
        if (!listeners.contains(l)) {
            listeners.add(l);
        }
    }

    public void removeListener(Listener l) { 
        listeners.remove(l); 
    }

    public void produtoDisponivel(String linkLoja){
        ProdutoEvent produtoEvent = new ProdutoEvent(this, linkLoja);
        notificaDisponivel(produtoEvent);
    }

    public void produtoPromocao(String linkLoja, String codigo) {
        PromocaoEvent promocaoEvent = new PromocaoEvent(this, linkLoja, codigo);
        notificaPromocao(promocaoEvent);
    }

    private void notificaDisponivel(ProdutoEvent p) {
        for (Listener l : listeners) l.notificaDisponivel(p);
    }

    private void notificaPromocao(PromocaoEvent p) {
        for (Listener l : listeners) l.notificaPromocao(p);
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

}

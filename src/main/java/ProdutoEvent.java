public class ProdutoEvent {
    private final Produto produto;
    private final String linkSite;

    public ProdutoEvent(Produto produto, String linkSite) {
        this.produto = produto;
        this.linkSite = linkSite;
    }
    
    public Produto getProduto() { 
        return produto; 
    }
    
    public String getLink() { 
        return linkSite; 
    }
}

public class PromocaoEvent extends ProdutoEvent {
    private final String codigoPromocional;

    public PromocaoEvent(Produto produto, String linkLoja, String codigoPromocional) {
        super(produto, linkLoja);
        this.codigoPromocional = codigoPromocional;
    }

    public String getCodigo() { 
        return codigoPromocional; 
    }
}

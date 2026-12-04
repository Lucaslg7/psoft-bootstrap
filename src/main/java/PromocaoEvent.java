public class PromocaoEvent {
    private final Produto produto;
    private final String codigoPromocional;

    public PromocaoEvent(Produto produto, String codigoPromocional) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        if (codigoPromocional == null || codigoPromocional.isBlank()) {
            throw new IllegalArgumentException("código promocional não pode ser vazio");
        }
        this.produto = produto;
        this.codigoPromocional = codigoPromocional;
    }

    public Produto getProduto() {
        return produto;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}

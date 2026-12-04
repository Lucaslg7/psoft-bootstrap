public class DisponivelEvent {
    private final Produto produto;

    public DisponivelEvent(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        this.produto = produto;
    }

    public Produto getProduto() {
        return produto;
    }
}

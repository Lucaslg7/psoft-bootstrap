import java.util.Objects;

public class Produto {
    private final String nome;
    private final String codigo;
    private final String categoria;
    private final String link;
    private double preco;
    private int quantidade;

    public Produto(String nome, String codigo, String categoria, double preco, int quantidade, String link) {
        this.nome = exigirTexto(nome, "nome");
        this.codigo = exigirTexto(codigo, "codigo");
        this.categoria = exigirTexto(categoria, "categoria");
        this.link = exigirTexto(link, "link");
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getLink() {
        return link;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean isDisponivel() {
        return quantidade > 0;
    }

    void setPreco(double preco) {
        if (!Double.isFinite(preco) || preco <= 0) {
            throw new IllegalArgumentException("preço deve ser positivo");
        }
        this.preco = preco;
    }

    void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("quantidade não pode ser negativa");
        }
        this.quantidade = quantidade;
    }

    private static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ser vazio");
        }
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Produto)) {
            return false;
        }
        return codigo.equals(((Produto) o).codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return nome + " (" + codigo + ")";
    }
}

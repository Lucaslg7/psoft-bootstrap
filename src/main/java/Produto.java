import java.util.Objects;

public abstract class Produto implements Elemento {
    private final String codigo;
    private final String nome;
    private final String descricao;
    private double preco;

    protected Produto(String codigo, String nome, String descricao, double preco) {
        this.codigo = exigirTexto(codigo, "codigo");
        this.nome = exigirTexto(nome, "nome");
        this.descricao = exigirTexto(descricao, "descricao");
        this.preco = validarPreco(preco);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void alterarPreco(double novoPreco) {
        this.preco = validarPreco(novoPreco);
    }

    @Override
    public double calcularPreco() {
        return preco;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Produto)) {
            return false;
        }
        return codigo.equals(((Produto) obj).codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{codigo=" + codigo + ", nome=" + nome + ", preco=" + preco + "}";
    }

    static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " não pode ser vazio");
        }
        return valor.trim();
    }

    private static double validarPreco(double preco) {
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("preco deve ser finito e não negativo");
        }
        return preco;
    }
}

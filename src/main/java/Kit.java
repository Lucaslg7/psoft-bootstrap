import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Kit implements Elemento {
    public static final int MIN_ITENS = 2;

    private final String codigo;
    private final List<Elemento> itens = new ArrayList<>();
    private boolean publicado;

    public Kit(String codigo) {
        this.codigo = Produto.exigirTexto(codigo, "codigo");
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isPublicado() {
        return publicado;
    }

    public void addItem(Elemento elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("elemento não pode ser nulo");
        }
        if (elemento == this || (elemento instanceof Kit && ((Kit) elemento).contem(this))) {
            throw new IllegalArgumentException("kit não pode conter a si mesmo, direta ou indiretamente");
        }
        if (itens.contains(elemento)) {
            throw new IllegalArgumentException("elemento já está no kit " + codigo);
        }
        itens.add(elemento);
    }

    public void removeItem(Elemento elemento) {
        if (!itens.contains(elemento)) {
            throw new IllegalArgumentException("elemento não está no kit " + codigo);
        }
        if (publicado && itens.size() - 1 < MIN_ITENS) {
            throw new IllegalStateException("kit " + codigo + " precisa manter pelo menos " + MIN_ITENS + " elementos");
        }
        itens.remove(elemento);
    }

    public List<Elemento> verItens() {
        return Collections.unmodifiableList(new ArrayList<>(itens));
    }

    boolean contem(Elemento alvo) {
        for (Elemento item : itens) {
            if (item.equals(alvo)) {
                return true;
            }
            if (item instanceof Kit && ((Kit) item).contem(alvo)) {
                return true;
            }
        }
        return false;
    }

    void publicar() {
        if (itens.size() < MIN_ITENS) {
            throw new IllegalStateException("kit " + codigo + " precisa de pelo menos " + MIN_ITENS + " elementos");
        }
        publicado = true;
    }

    void despublicar() {
        publicado = false;
    }

    @Override
    public double calcularPreco() {
        double total = 0;
        for (Elemento item : itens) {
            total += item.calcularPreco();
        }
        return total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kit)) {
            return false;
        }
        return codigo.equals(((Kit) obj).codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return "Kit{codigo=" + codigo + ", itens=" + itens + "}";
    }
}

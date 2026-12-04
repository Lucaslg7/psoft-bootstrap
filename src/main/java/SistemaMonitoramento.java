import java.util.ArrayList;
import java.util.List;

public class SistemaMonitoramento {
    private final List<SistemaListener> listeners = new ArrayList<>();

    public SistemaMonitoramento() {
    }

    public void addListener(SistemaListener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("listener não pode ser nulo");
        }
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(SistemaListener listener) {
        listeners.remove(listener);
    }

    public void atualizarQuantidade(Produto produto, int novaQuantidade) {
        exigirProduto(produto);
        boolean estavaIndisponivel = !produto.isDisponivel();
        produto.setQuantidade(novaQuantidade);
        if (estavaIndisponivel && produto.isDisponivel()) {
            notificaDisponivel(new DisponivelEvent(produto));
        }
    }

    public void iniciarPromocao(Produto produto, double precoPromocional, String codigoPromocional) {
        exigirProduto(produto);
        if (precoPromocional >= produto.getPreco()) {
            throw new IllegalArgumentException("preço promocional deve ser menor que o preço atual");
        }
        PromocaoEvent evento = new PromocaoEvent(produto, codigoPromocional);
        produto.setPreco(precoPromocional);
        notificaPromocao(evento);
    }

    private void notificaDisponivel(DisponivelEvent evento) {
        for (SistemaListener listener : new ArrayList<>(listeners)) {
            listener.notificaDisponivel(evento);
        }
    }

    private void notificaPromocao(PromocaoEvent evento) {
        for (SistemaListener listener : new ArrayList<>(listeners)) {
            listener.notificaPromocao(evento);
        }
    }

    private static void exigirProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
    }
}

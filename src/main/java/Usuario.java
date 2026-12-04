import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Usuario extends NotificacaoAdapter {
    private final String cpf;
    private final String nome;
    private final String email;
    private final String telefone;
    private final Set<Produto> alertas = new HashSet<>();
    private final List<String> notificacoes = new ArrayList<>();

    public Usuario(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    public void criarAlerta(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        alertas.add(produto);
    }

    public void removerAlerta(Produto produto) {
        alertas.remove(produto);
    }

    public boolean temAlerta(Produto produto) {
        return alertas.contains(produto);
    }

    @Override
    public void notificaDisponivel(DisponivelEvent evento) {
        Produto produto = evento.getProduto();
        if (temAlerta(produto)) {
            notificacoes.add(produto.getNome() + " está disponível: " + produto.getLink());
        }
    }

    @Override
    public void notificaPromocao(PromocaoEvent evento) {
        Produto produto = evento.getProduto();
        if (temAlerta(produto)) {
            notificacoes.add(produto.getNome() + " entrou em promoção: " + produto.getLink()
                    + " (código: " + evento.getCodigoPromocional() + ")");
        }
    }

    public List<String> getNotificacoes() {
        return Collections.unmodifiableList(notificacoes);
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }
}

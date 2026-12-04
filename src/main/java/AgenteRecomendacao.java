import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends NotificacaoAdapter {
    private final String cnpj;
    private final String nome;
    private final String email;
    private final String telefone;
    private final Map<String, List<Produto>> recomendacoesPorCategoria = new HashMap<>();

    public AgenteRecomendacao(String cnpj, String nome, String email, String telefone) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    @Override
    public void notificaPromocao(PromocaoEvent evento) {
        Produto produto = evento.getProduto();
        List<Produto> recomendados = recomendacoesPorCategoria
                .computeIfAbsent(produto.getCategoria(), categoria -> new ArrayList<>());
        if (!recomendados.contains(produto)) {
            recomendados.add(produto);
        }
    }

    public List<Produto> getRecomendados(String categoria) {
        return Collections.unmodifiableList(
                recomendacoesPorCategoria.getOrDefault(categoria, Collections.emptyList()));
    }

    public String getCnpj() {
        return cnpj;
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

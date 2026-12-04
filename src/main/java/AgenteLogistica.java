import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AgenteLogistica extends NotificacaoAdapter {
    private static final double LIMITE_EXPRESSA_KM = 100.0;
    private static final double TAXA_CONVENCIONAL = 10.0;
    private static final double TAXA_EXPRESSA = 25.0;
    private static final double CUSTO_POR_KM = 0.5;

    private final String cnpj;
    private final String nome;
    private final String email;
    private final String telefone;
    private final Map<String, Double> distanciaPorRegiao = new LinkedHashMap<>();
    private final List<String> entregasPlanejadas = new ArrayList<>();

    public AgenteLogistica(String cnpj, String nome, String email, String telefone) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    public void addRegiao(String regiao, double distanciaKm) {
        if (regiao == null || regiao.isBlank()) {
            throw new IllegalArgumentException("região não pode ser vazia");
        }
        if (distanciaKm < 0) {
            throw new IllegalArgumentException("distância não pode ser negativa");
        }
        distanciaPorRegiao.put(regiao, distanciaKm);
    }

    public String calcularMelhorEntrega(String regiao) {
        Double distancia = distanciaPorRegiao.get(regiao);
        if (distancia == null) {
            throw new IllegalArgumentException("região não atendida: " + regiao);
        }
        if (distancia <= LIMITE_EXPRESSA_KM) {
            return String.format("Expressa (R$ %.2f)", TAXA_EXPRESSA + CUSTO_POR_KM * distancia);
        }
        return String.format("Convencional (R$ %.2f)", TAXA_CONVENCIONAL + CUSTO_POR_KM * distancia);
    }

    @Override
    public void notificaDisponivel(DisponivelEvent evento) {
        Produto produto = evento.getProduto();
        for (String regiao : distanciaPorRegiao.keySet()) {
            entregasPlanejadas.add(produto.getNome() + " -> " + regiao + ": " + calcularMelhorEntrega(regiao));
        }
    }

    public List<String> getEntregasPlanejadas() {
        return Collections.unmodifiableList(entregasPlanejadas);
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Sistema {
    private final Map<String, Produto> produtos = new HashMap<>();
    private final Map<String, Kit> kits = new HashMap<>();

    public Sistema() {
    }

    public void addProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        exigirCodigoLivre(produto.getCodigo());
        produtos.put(produto.getCodigo(), produto);
    }

    public void removeProduto(String codigo) {
        Produto produto = buscarProduto(codigo);
        if (kits.values().stream().anyMatch(kit -> kit.contem(produto))) {
            throw new IllegalStateException("produto " + codigo + " pertence a um kit");
        }
        produtos.remove(codigo);
    }

    public void alterarPrecoProduto(String codigo, double novoPreco) {
        buscarProduto(codigo).alterarPreco(novoPreco);
    }

    public void addKit(Kit kit) {
        if (kit == null) {
            throw new IllegalArgumentException("kit não pode ser nulo");
        }
        exigirCodigoLivre(kit.getCodigo());
        kit.publicar();
        kits.put(kit.getCodigo(), kit);
    }

    public void removeKit(String codigo) {
        Kit kit = buscarKit(codigo);
        if (kits.values().stream().anyMatch(outro -> outro != kit && outro.contem(kit))) {
            throw new IllegalStateException("kit " + codigo + " pertence a outro kit");
        }
        kit.despublicar();
        kits.remove(codigo);
    }

    public void addProdutoKit(String codigoKit, String codigoProduto) {
        buscarKit(codigoKit).addItem(buscarProduto(codigoProduto));
    }

    public void addKitKit(String codigoKitPai, String codigoKit) {
        buscarKit(codigoKitPai).addItem(buscarKit(codigoKit));
    }

    public void removeProdutoKit(String codigoKit, String codigoProduto) {
        buscarKit(codigoKit).removeItem(buscarProduto(codigoProduto));
    }

    public void removeKitKit(String codigoKitPai, String codigoKit) {
        buscarKit(codigoKitPai).removeItem(buscarKit(codigoKit));
    }

    public double verPrecoProduto(String codigo) {
        return buscarProduto(codigo).calcularPreco();
    }

    public double verPrecoKit(String codigo) {
        return buscarKit(codigo).calcularPreco();
    }

    public List<Produto> verProdutos() {
        return new ArrayList<>(produtos.values());
    }

    public List<Kit> verKits() {
        return new ArrayList<>(kits.values());
    }

    private void exigirCodigoLivre(String codigo) {
        if (produtos.containsKey(codigo) || kits.containsKey(codigo)) {
            throw new IllegalArgumentException("já existe produto ou kit com código " + codigo);
        }
    }

    private Produto buscarProduto(String codigo) {
        Produto produto = produtos.get(codigo);
        if (produto == null) {
            throw new IllegalArgumentException("produto não encontrado: " + codigo);
        }
        return produto;
    }

    private Kit buscarKit(String codigo) {
        Kit kit = kits.get(codigo);
        if (kit == null) {
            throw new IllegalArgumentException("kit não encontrado: " + codigo);
        }
        return kit;
    }

    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        Livro livro = new Livro("L1", "Clean Code", "Livro de engenharia de software", 100.0);
        Acessorio mouse = new Acessorio("A1", "Mouse", "Mouse sem fio", 80.0);
        Computador notebook = new Computador("C1", "Notebook", "Notebook 16GB", 3500.0);
        sistema.addProduto(livro);
        sistema.addProduto(mouse);
        sistema.addProduto(notebook);

        Kit kitLeitura = new Kit("K1");
        kitLeitura.addItem(livro);
        kitLeitura.addItem(mouse);
        sistema.addKit(kitLeitura);

        Kit kitTrabalho = new Kit("K2");
        kitTrabalho.addItem(notebook);
        kitTrabalho.addItem(kitLeitura);
        sistema.addKit(kitTrabalho);

        System.out.println("Preço do livro: " + sistema.verPrecoProduto("L1"));
        System.out.println("Preço do kit K1: " + sistema.verPrecoKit("K1"));
        System.out.println("Preço do kit K2: " + sistema.verPrecoKit("K2"));
    }
}

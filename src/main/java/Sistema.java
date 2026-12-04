public class Sistema {
    public static void main(String[] args) {
        SistemaMonitoramento monitoramento = new SistemaMonitoramento();

        Produto notebook = new Produto("Notebook", "P001", "Informática", 3500.0, 0, "https://loja.exemplo/p001");
        Produto fone = new Produto("Fone de ouvido", "P002", "Áudio", 250.0, 10, "https://loja.exemplo/p002");

        Usuario usuario = new Usuario("123.456.789-00", "Ana", "ana@exemplo.com", "83999990000");
        AgenteLogistica logistica = new AgenteLogistica("11.111.111/0001-11", "Logística", "log@exemplo.com", "8333330000");
        AgenteRecomendacao recomendacao = new AgenteRecomendacao("22.222.222/0001-22", "Recomendação", "rec@exemplo.com", "8333331111");

        logistica.addRegiao("Campina Grande", 20.0);
        logistica.addRegiao("Recife", 200.0);

        usuario.criarAlerta(notebook);
        usuario.criarAlerta(fone);

        monitoramento.addListener(usuario);
        monitoramento.addListener(logistica);
        monitoramento.addListener(recomendacao);

        monitoramento.atualizarQuantidade(notebook, 5);
        monitoramento.iniciarPromocao(fone, 199.9, "FONE10");

        System.out.println("Notificações de " + usuario.getNome() + ":");
        usuario.getNotificacoes().forEach(n -> System.out.println("  " + n));
        System.out.println("Entregas planejadas:");
        logistica.getEntregasPlanejadas().forEach(e -> System.out.println("  " + e));
        System.out.println("Recomendados em Áudio: " + recomendacao.getRecomendados("Áudio"));
    }
}

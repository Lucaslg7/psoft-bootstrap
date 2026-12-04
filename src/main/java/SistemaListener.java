public interface SistemaListener {
    void notificaDisponivel(DisponivelEvent evento);

    void notificaPromocao(PromocaoEvent evento);
}

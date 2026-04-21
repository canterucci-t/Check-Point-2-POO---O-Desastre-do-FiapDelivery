package br.com.fiapdelivery.model;
public class Rota {

    private final Pacote pacote;
    private final Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        if (pacote == null) {
            throw new IllegalArgumentException("A rota precisa de um pacote.");
        }
        if (veiculo == null) {
            throw new IllegalArgumentException("A rota precisa de um veiculo.");
        }
        if (!veiculo.suporta(pacote)) {
            throw new IllegalArgumentException("O peso do pacote excede a capacidade do veiculo.");
        }

        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public Pacote getPacote() {
        return pacote;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void iniciarEntrega() {
        pacote.atualizarStatus(StatusPacote.SAIU_PARA_ENTREGA);
        System.out.println("Levando o pacote " + pacote.getCodigo() + " no veiculo " + veiculo.getPlaca());
    }

    public void concluirEntrega() {
        pacote.atualizarStatus(StatusPacote.ENTREGUE);
    }

    public String getResumoEntrega() {
        return pacote.getResumo() + " | " + veiculo.getDescricao();
    }
}

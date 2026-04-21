package br.com.fiapdelivery.model;
public class Caminhao extends Veiculo {

    private final int quantidadeEixos;

    public Caminhao(String placa, double capacidadeEmKg, int quantidadeEixos) {
        super(placa, capacidadeEmKg);
        if (quantidadeEixos <= 0) {
            throw new IllegalArgumentException("A quantidade de eixos deve ser maior que zero.");
        }
        this.quantidadeEixos = quantidadeEixos;
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", eixos=" + quantidadeEixos;
    }
}

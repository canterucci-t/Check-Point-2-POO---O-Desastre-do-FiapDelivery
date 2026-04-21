package br.com.fiapdelivery.model;
public class Moto extends Veiculo {

    private final boolean possuiBau;

    public Moto(String placa, double capacidadeEmKg, boolean possuiBau) {
        super(placa, capacidadeEmKg);
        this.possuiBau = possuiBau;
    }

    public boolean isPossuiBau() {
        return possuiBau;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", possuiBau=" + possuiBau;
    }
}

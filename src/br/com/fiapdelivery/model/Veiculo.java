package br.com.fiapdelivery.model;
public abstract class Veiculo {

    private final String placa;
    private final double capacidadeEmKg;

    protected Veiculo(String placa, double capacidadeEmKg) {
        this.placa = validarPlaca(placa);
        this.capacidadeEmKg = validarCapacidade(capacidadeEmKg);
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidadeEmKg() {
        return capacidadeEmKg;
    }

    public boolean suporta(Pacote pacote) {
        return pacote != null && pacote.getPesoEmKg() <= capacidadeEmKg;
    }

    public String getDescricao() {
        return getClass().getSimpleName()
            + " placa=" + placa
            + ", capacidade=" + capacidadeEmKg + " kg";
    }

    private String validarPlaca(String placaInformada) {
        if (placaInformada == null || placaInformada.isBlank()) {
            throw new IllegalArgumentException("A placa do veiculo deve ser informada.");
        }
        return placaInformada.trim().toUpperCase();
    }

    private double validarCapacidade(double capacidadeInformada) {
        if (capacidadeInformada <= 0) {
            throw new IllegalArgumentException("A capacidade do veiculo deve ser maior que zero.");
        }
        return capacidadeInformada;
    }
}

package br.com.fiapdelivery.model;
public class Pacote {

    private final String codigo;
    private final double pesoEmKg;
    private StatusPacote status;

    public Pacote(String codigo, double pesoEmKg, StatusPacote status) {
        this.codigo = validarCodigo(codigo);
        this.pesoEmKg = validarPeso(pesoEmKg);
        this.status = validarStatus(status);
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoEmKg() {
        return pesoEmKg;
    }

    public StatusPacote getStatus() {
        return status;
    }

    public void atualizarStatus(StatusPacote novoStatus) {
        status = validarStatus(novoStatus);
    }

    public String getResumo() {
        return "Pacote codigo=" + codigo
            + ", peso=" + pesoEmKg + " kg"
            + ", status=" + status.getDescricao();
    }

    private String validarCodigo(String codigoInformado) {
        if (codigoInformado == null || codigoInformado.isBlank()) {
            throw new IllegalArgumentException("O codigo do pacote deve ser informado.");
        }
        return codigoInformado.trim().toUpperCase();
    }

    private double validarPeso(double pesoInformado) {
        if (pesoInformado <= 0) {
            throw new IllegalArgumentException("O peso do pacote deve ser maior que zero.");
        }
        return pesoInformado;
    }

    private StatusPacote validarStatus(StatusPacote statusInformado) {
        if (statusInformado == null) {
            throw new IllegalArgumentException("O status do pacote deve ser informado.");
        }
        return statusInformado;
    }
}

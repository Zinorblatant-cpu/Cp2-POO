package br.com.fiap.entrega.modelo;

/**
 * Representa um pacote manipulado pela plataforma logistica.
 */
public class PacoteEntrega {

    private final String codigoRastreio;
    private final double pesoKg;
    private StatusPacote status;

    public PacoteEntrega(String codigoRastreio, double pesoKg) {
        this(codigoRastreio, pesoKg, StatusPacote.PENDENTE);
    }

    public PacoteEntrega(String codigoRastreio, double pesoKg, StatusPacote status) {
        if (codigoRastreio == null || codigoRastreio.isBlank()) {
            throw new IllegalArgumentException("codigoRastreio deve ser informado.");
        }
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("pesoKg deve ser maior que zero.");
        }
        if (status == null) {
            throw new IllegalArgumentException("status deve ser informado.");
        }

        this.codigoRastreio = codigoRastreio.trim().toUpperCase();
        this.pesoKg = pesoKg;
        this.status = status;
    }

    public String getCodigoRastreio() {
        return codigoRastreio;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public StatusPacote getStatus() {
        return status;
    }

    public void atualizarStatus(StatusPacote novoStatus) {
        if (novoStatus == null) {
            throw new IllegalArgumentException("novoStatus deve ser informado.");
        }
        this.status = novoStatus;
    }
}

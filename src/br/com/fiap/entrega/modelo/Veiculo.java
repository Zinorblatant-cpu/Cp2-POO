package br.com.fiap.entrega.modelo;

/**
 * Abstracao base para qualquer veiculo utilizado no sistema de entregas.
 */
public abstract class Veiculo {

    private final String placa;
    private final double capacidadeKg;

    protected Veiculo(String placa, double capacidadeKg) {
        this.placa = validarPlaca(placa);
        this.capacidadeKg = validarPositivo(capacidadeKg, "capacidadeKg");
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    public boolean suportaPeso(double pesoPacoteKg) {
        return pesoPacoteKg <= capacidadeKg;
    }

    public abstract String getTipoVeiculo();

    private String validarPlaca(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("placa deve ser informada.");
        }
        return valor.trim().toUpperCase();
    }

    protected double validarPositivo(double valor, String nomeCampo) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nomeCampo + " deve ser maior que zero.");
        }
        return valor;
    }
}

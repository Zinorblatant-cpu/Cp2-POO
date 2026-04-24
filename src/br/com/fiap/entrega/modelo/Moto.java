package br.com.fiap.entrega.modelo;

/**
 * Transporte leve para entregas pequenas e mais rapidas.
 */
public class Moto extends Veiculo {

    private final boolean possuiBau;

    public Moto(String placa, double capacidadeKg, boolean possuiBau) {
        super(placa, capacidadeKg);
        this.possuiBau = possuiBau;
    }

    public boolean isPossuiBau() {
        return possuiBau;
    }

    @Override
    public String getTipoVeiculo() {
        return "Moto";
    }
}

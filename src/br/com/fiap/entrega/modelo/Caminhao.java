package br.com.fiap.entrega.modelo;

/**
 * Transporte de maior porte para entregas mais pesadas.
 */
public class Caminhao extends Veiculo {

    private final int quantidadeEixos;

    public Caminhao(String placa, double capacidadeKg, int quantidadeEixos) {
        super(placa, capacidadeKg);
        if (quantidadeEixos <= 0) {
            throw new IllegalArgumentException("quantidadeEixos deve ser maior que zero.");
        }
        this.quantidadeEixos = quantidadeEixos;
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }

    @Override
    public String getTipoVeiculo() {
        return "Caminhao";
    }
}

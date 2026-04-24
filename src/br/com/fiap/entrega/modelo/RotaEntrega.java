package br.com.fiap.entrega.modelo;

/**
 * Associa um pacote ao veiculo responsavel pela entrega.
 */
public class RotaEntrega {

    private final PacoteEntrega pacote;
    private final Veiculo veiculo;

    public RotaEntrega(PacoteEntrega pacote, Veiculo veiculo) {
        if (pacote == null) {
            throw new IllegalArgumentException("pacote deve ser informado.");
        }
        if (veiculo == null) {
            throw new IllegalArgumentException("veiculo deve ser informado.");
        }
        if (!veiculo.suportaPeso(pacote.getPesoKg())) {
            throw new IllegalArgumentException("A capacidade do veiculo e insuficiente para este pacote.");
        }

        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public PacoteEntrega getPacote() {
        return pacote;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public String iniciarEntrega() {
        pacote.atualizarStatus(StatusPacote.EM_TRANSPORTE);
        return "Levando pacote " + pacote.getCodigoRastreio()
                + " no veiculo " + veiculo.getTipoVeiculo()
                + " " + veiculo.getPlaca()
                + ". Status atual: " + pacote.getStatus() + ".";
    }

    public String finalizarEntrega() {
        pacote.atualizarStatus(StatusPacote.ENTREGUE);
        return "Pacote " + pacote.getCodigoRastreio()
                + " entregue com sucesso pelo "
                + veiculo.getTipoVeiculo()
                + " " + veiculo.getPlaca()
                + ". Status atual: " + pacote.getStatus() + ".";
    }
}

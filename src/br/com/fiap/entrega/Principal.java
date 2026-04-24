package br.com.fiap.entrega;

import br.com.fiap.entrega.modelo.Caminhao;
import br.com.fiap.entrega.modelo.Moto;
import br.com.fiap.entrega.modelo.PacoteEntrega;
import br.com.fiap.entrega.modelo.RotaEntrega;
import br.com.fiap.entrega.modelo.StatusPacote;
import br.com.fiap.entrega.modelo.Veiculo;

public class Principal {

    public static void main(String[] args) {
        System.out.println("===== TESTES DE SUCESSO =====");
        executarTesteComSucesso("Entrega valida com caminhao", Principal::testarEntregaComCaminhao);
        executarTesteComSucesso("Entrega valida com moto", Principal::testarEntregaComMoto);
        executarTesteComSucesso("Normalizacao de placa e codigo", Principal::testarNormalizacaoDeDados);
        executarTesteComSucesso("Atualizacao manual de status", Principal::testarAtualizacaoManualDeStatus);

        System.out.println();
        System.out.println("===== TESTES DE ERRO ESPERADO =====");
        executarTesteComErroEsperado(
                "Caminhao com placa em branco",
                "placa deve ser informada.",
                () -> new Caminhao("   ", 500.0, 4)
        );
        executarTesteComErroEsperado(
                "Veiculo com capacidade negativa",
                "capacidadeKg deve ser maior que zero.",
                () -> new Moto("AAA1B22", -10.0, true)
        );
        executarTesteComErroEsperado(
                "Caminhao com zero eixos",
                "quantidadeEixos deve ser maior que zero.",
                () -> new Caminhao("BBB2C33", 500.0, 0)
        );
        executarTesteComErroEsperado(
                "Pacote com codigo em branco",
                "codigoRastreio deve ser informado.",
                () -> new PacoteEntrega("   ", 2.0)
        );
        executarTesteComErroEsperado(
                "Pacote com peso zerado",
                "pesoKg deve ser maior que zero.",
                () -> new PacoteEntrega("PK001", 0.0)
        );
        executarTesteComErroEsperado(
                "Pacote com status nulo",
                "status deve ser informado.",
                () -> new PacoteEntrega("PK002", 1.0, null)
        );
        executarTesteComErroEsperado(
                "Atualizacao com status nulo",
                "novoStatus deve ser informado.",
                () -> {
                    PacoteEntrega pacote = new PacoteEntrega("PK003", 1.0);
                    pacote.atualizarStatus(null);
                }
        );
        executarTesteComErroEsperado(
                "Rota sem pacote",
                "pacote deve ser informado.",
                () -> {
                    Veiculo veiculo = new Caminhao("CCC3D44", 300.0, 2);
                    new RotaEntrega(null, veiculo);
                }
        );
        executarTesteComErroEsperado(
                "Rota sem veiculo",
                "veiculo deve ser informado.",
                () -> {
                    PacoteEntrega pacote = new PacoteEntrega("PK004", 3.0);
                    new RotaEntrega(pacote, null);
                }
        );
        executarTesteComErroEsperado(
                "Rota com capacidade insuficiente",
                "A capacidade do veiculo e insuficiente para este pacote.",
                () -> {
                    Veiculo veiculo = new Moto("DDD4E55", 5.0, true);
                    PacoteEntrega pacote = new PacoteEntrega("PK005", 8.0);
                    new RotaEntrega(pacote, veiculo);
                }
        );
    }

    private static void testarEntregaComCaminhao() {
        Veiculo caminhao = new Caminhao("ABC1D23", 500.0, 4);
        PacoteEntrega eletronicos = new PacoteEntrega("BR999", 10.5);
        RotaEntrega rotaCaminhao = new RotaEntrega(eletronicos, caminhao);

        System.out.println(rotaCaminhao.iniciarEntrega());
        System.out.println(rotaCaminhao.finalizarEntrega());
    }

    private static void testarEntregaComMoto() {
        Veiculo moto = new Moto("XYZ9K87", 20.0, true);
        PacoteEntrega documentos = new PacoteEntrega("BR1000", 1.2);
        RotaEntrega rotaMoto = new RotaEntrega(documentos, moto);

        System.out.println(rotaMoto.iniciarEntrega());
        System.out.println(rotaMoto.finalizarEntrega());
    }

    private static void testarNormalizacaoDeDados() {
        Veiculo caminhao = new Caminhao(" abc1d23 ", 400.0, 3);
        PacoteEntrega pacote = new PacoteEntrega(" br1010 ", 5.0);

        System.out.println("Placa normalizada: " + caminhao.getPlaca());
        System.out.println("Codigo normalizado: " + pacote.getCodigoRastreio());
    }

    private static void testarAtualizacaoManualDeStatus() {
        PacoteEntrega pacote = new PacoteEntrega("BR2000", 2.5, StatusPacote.PENDENTE);

        pacote.atualizarStatus(StatusPacote.EM_TRANSPORTE);
        System.out.println("Status apos atualizacao manual: " + pacote.getStatus());
    }

    private static void executarTesteComSucesso(String nomeTeste, Runnable teste) {
        try {
            System.out.println("[INICIO] " + nomeTeste);
            teste.run();
            System.out.println("[OK] " + nomeTeste);
        } catch (Exception e) {
            System.out.println("[FALHA] " + nomeTeste + " -> erro nao esperado: " + e.getMessage());
        }
        System.out.println();
    }

    private static void executarTesteComErroEsperado(String nomeTeste, String mensagemEsperada, Runnable teste) {
        try {
            System.out.println("[INICIO] " + nomeTeste);
            teste.run();
            System.out.println("[FALHA] " + nomeTeste + " -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            if (mensagemEsperada.equals(e.getMessage())) {
                System.out.println("[OK] " + nomeTeste + " -> erro validado: " + e.getMessage());
            } else {
                System.out.println("[FALHA] " + nomeTeste + " -> mensagem inesperada: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("[FALHA] " + nomeTeste + " -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }
        System.out.println();
    }
}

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
        testarEntregaComCaminhao();
        testarEntregaComMoto();
        testarNormalizacaoDeDados();
        testarAtualizacaoManualDeStatus();

        System.out.println();
        System.out.println("===== TESTES DE ERRO ESPERADO =====");
        testarCaminhaoComPlacaEmBranco();
        testarVeiculoComCapacidadeNegativa();
        testarCaminhaoComZeroEixos();
        testarPacoteComCodigoEmBranco();
        testarPacoteComPesoZerado();
        testarPacoteComStatusNulo();
        testarAtualizacaoComStatusNulo();
        testarRotaSemPacote();
        testarRotaSemVeiculo();
        testarRotaComCapacidadeInsuficiente();
    }

    private static void testarEntregaComCaminhao() {
        System.out.println("[INICIO] Entrega valida com caminhao");

        try {
            // Aqui validamos o fluxo mais comum: criar os objetos e concluir a entrega sem erro.
            Veiculo caminhao = new Caminhao("ABC1D23", 500.0, 4);
            PacoteEntrega eletronicos = new PacoteEntrega("BR999", 10.5);
            RotaEntrega rotaCaminhao = new RotaEntrega(eletronicos, caminhao);

            System.out.println(rotaCaminhao.iniciarEntrega());
            System.out.println(rotaCaminhao.finalizarEntrega());
            System.out.println("[OK] Entrega valida com caminhao");
        } catch (Exception e) {
            System.out.println("[FALHA] Entrega valida com caminhao -> erro nao esperado: " + e.getMessage());
        }

        System.out.println();
    }

    private static void testarEntregaComMoto() {
        System.out.println("[INICIO] Entrega valida com moto");

        try {
            // Este caso mostra que a rota funciona com outro tipo de veiculo sem mudar a regra de negocio.
            Veiculo moto = new Moto("XYZ9K87", 20.0, true);
            PacoteEntrega documentos = new PacoteEntrega("BR1000", 1.2);
            RotaEntrega rotaMoto = new RotaEntrega(documentos, moto);

            System.out.println(rotaMoto.iniciarEntrega());
            System.out.println(rotaMoto.finalizarEntrega());
            System.out.println("[OK] Entrega valida com moto");
        } catch (Exception e) {
            System.out.println("[FALHA] Entrega valida com moto -> erro nao esperado: " + e.getMessage());
        }

        System.out.println();
    }

    private static void testarNormalizacaoDeDados() {
        System.out.println("[INICIO] Normalizacao de placa e codigo");

        try {
            // A ideia aqui e confirmar se os dados entram de um jeito e saem padronizados.
            Veiculo caminhao = new Caminhao(" abc1d23 ", 400.0, 3);
            PacoteEntrega pacote = new PacoteEntrega(" br1010 ", 5.0);

            System.out.println("Placa normalizada: " + caminhao.getPlaca());
            System.out.println("Codigo normalizado: " + pacote.getCodigoRastreio());
            System.out.println("[OK] Normalizacao de placa e codigo");
        } catch (Exception e) {
            System.out.println("[FALHA] Normalizacao de placa e codigo -> erro nao esperado: " + e.getMessage());
        }

        System.out.println();
    }

    private static void testarAtualizacaoManualDeStatus() {
        System.out.println("[INICIO] Atualizacao manual de status");

        try {
            // Nem todo status precisa mudar pela rota; aqui testamos a alteracao direta no objeto.
            PacoteEntrega pacote = new PacoteEntrega("BR2000", 2.5, StatusPacote.PENDENTE);

            pacote.atualizarStatus(StatusPacote.EM_TRANSPORTE);
            System.out.println("Status apos atualizacao manual: " + pacote.getStatus());
            System.out.println("[OK] Atualizacao manual de status");
        } catch (Exception e) {
            System.out.println("[FALHA] Atualizacao manual de status -> erro nao esperado: " + e.getMessage());
        }

        System.out.println();
    }

    private static void testarCaminhaoComPlacaEmBranco() {
        System.out.println("[INICIO] Caminhao com placa em branco");

        try {
            // Este teste garante que o sistema nao aceite um veiculo sem identificacao valida.
            new Caminhao("   ", 500.0, 4);
            System.out.println("[FALHA] Caminhao com placa em branco -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Caminhao com placa em branco", "placa deve ser informada.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Caminhao com placa em branco -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarVeiculoComCapacidadeNegativa() {
        System.out.println("[INICIO] Veiculo com capacidade negativa");

        try {
            new Moto("AAA1B22", -10.0, true);
            System.out.println("[FALHA] Veiculo com capacidade negativa -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Veiculo com capacidade negativa", "capacidadeKg deve ser maior que zero.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Veiculo com capacidade negativa -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarCaminhaoComZeroEixos() {
        System.out.println("[INICIO] Caminhao com zero eixos");

        try {
            new Caminhao("BBB2C33", 500.0, 0);
            System.out.println("[FALHA] Caminhao com zero eixos -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Caminhao com zero eixos", "quantidadeEixos deve ser maior que zero.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Caminhao com zero eixos -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarPacoteComCodigoEmBranco() {
        System.out.println("[INICIO] Pacote com codigo em branco");

        try {
            new PacoteEntrega("   ", 2.0);
            System.out.println("[FALHA] Pacote com codigo em branco -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Pacote com codigo em branco", "codigoRastreio deve ser informado.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Pacote com codigo em branco -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarPacoteComPesoZerado() {
        System.out.println("[INICIO] Pacote com peso zerado");

        try {
            new PacoteEntrega("PK001", 0.0);
            System.out.println("[FALHA] Pacote com peso zerado -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Pacote com peso zerado", "pesoKg deve ser maior que zero.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Pacote com peso zerado -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarPacoteComStatusNulo() {
        System.out.println("[INICIO] Pacote com status nulo");

        try {
            new PacoteEntrega("PK002", 1.0, null);
            System.out.println("[FALHA] Pacote com status nulo -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Pacote com status nulo", "status deve ser informado.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Pacote com status nulo -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarAtualizacaoComStatusNulo() {
        System.out.println("[INICIO] Atualizacao com status nulo");

        try {
            PacoteEntrega pacote = new PacoteEntrega("PK003", 1.0);
            pacote.atualizarStatus(null);
            System.out.println("[FALHA] Atualizacao com status nulo -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Atualizacao com status nulo", "novoStatus deve ser informado.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Atualizacao com status nulo -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarRotaSemPacote() {
        System.out.println("[INICIO] Rota sem pacote");

        try {
            Veiculo veiculo = new Caminhao("CCC3D44", 300.0, 2);
            new RotaEntrega(null, veiculo);
            System.out.println("[FALHA] Rota sem pacote -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Rota sem pacote", "pacote deve ser informado.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Rota sem pacote -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarRotaSemVeiculo() {
        System.out.println("[INICIO] Rota sem veiculo");

        try {
            PacoteEntrega pacote = new PacoteEntrega("PK004", 3.0);
            new RotaEntrega(pacote, null);
            System.out.println("[FALHA] Rota sem veiculo -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Rota sem veiculo", "veiculo deve ser informado.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Rota sem veiculo -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void testarRotaComCapacidadeInsuficiente() {
        System.out.println("[INICIO] Rota com capacidade insuficiente");

        try {
            // Aqui forcamos um pacote mais pesado que a capacidade da moto para validar a regra.
            Veiculo veiculo = new Moto("DDD4E55", 5.0, true);
            PacoteEntrega pacote = new PacoteEntrega("PK005", 8.0);
            new RotaEntrega(pacote, veiculo);
            System.out.println("[FALHA] Rota com capacidade insuficiente -> o erro esperado nao foi lancado.");
        } catch (IllegalArgumentException e) {
            validarMensagem("Rota com capacidade insuficiente", "A capacidade do veiculo e insuficiente para este pacote.", e);
        } catch (Exception e) {
            System.out.println("[FALHA] Rota com capacidade insuficiente -> tipo de erro inesperado: " + e.getClass().getSimpleName());
        }

        System.out.println();
    }

    private static void validarMensagem(String nomeTeste, String mensagemEsperada, IllegalArgumentException e) {
        if (mensagemEsperada.equals(e.getMessage())) {
            System.out.println("[OK] " + nomeTeste + " -> erro validado: " + e.getMessage());
        } else {
            System.out.println("[FALHA] " + nomeTeste + " -> mensagem inesperada: " + e.getMessage());
        }
    }
}

package br.com.fiapdelivery.app;

import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;
import br.com.fiapdelivery.model.StatusPacote;
import br.com.fiapdelivery.model.Veiculo;
public class Principal {

    public static void main(String[] args) {
        Veiculo caminhao = new Caminhao("ABC1234", 500.0, 6);
        Pacote pacoteCaminhao = new Pacote("BR999", 10.5, StatusPacote.PENDENTE);
        executarEntrega(new Rota(pacoteCaminhao, caminhao));

        Veiculo moto = new Moto("XYZ9876", 20.0, true);
        Pacote pacoteMoto = new Pacote("BR123", 2.0, StatusPacote.PENDENTE);
        executarEntrega(new Rota(pacoteMoto, moto));
    }

    private static void executarEntrega(Rota rota) {
        System.out.println(rota.getResumoEntrega());
        rota.iniciarEntrega();
        rota.concluirEntrega();
        System.out.println("Status final: " + rota.getPacote().getStatus().getDescricao());
        System.out.println();
    }
}

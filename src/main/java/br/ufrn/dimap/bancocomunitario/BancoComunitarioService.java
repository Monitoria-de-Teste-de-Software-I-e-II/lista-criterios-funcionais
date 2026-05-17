package br.ufrn.dimap.bancocomunitario;

public class BancoComunitarioService {

    public Double calcularMontantePago24Meses(Double rendaMensal, Integer anosParticipacao, Double valorSolicitado) {
        double taxa;
        double limite;

        if (rendaMensal == null || anosParticipacao == null || valorSolicitado == null) {
            throw new IllegalArgumentException("Dados inválidos");
        }

        if (rendaMensal <= 0 || anosParticipacao < 0 || valorSolicitado <= 0) {
            throw new IllegalArgumentException("Dados inválidos");
        }

        if (rendaMensal <= 1000) {
            taxa = 0.01;
            limite = 2000;
        } else if (rendaMensal <= 3000) {
            taxa = 0.015;
            limite = 5000;
        } else {
            taxa = 0.02;
            limite = 10000;
        }

        if (valorSolicitado > limite) {
            throw new IllegalArgumentException("Valor excede o limite");
        }

        if (anosParticipacao >= 1 && anosParticipacao <= 3) {
            taxa -= 0.0025;
        } else if (anosParticipacao > 3) {
            taxa -= 0.005;
        }

        return valorSolicitado * (1.0 + (taxa * 24.0));
    }
}

package br.ufrn.dimap.estacionamento;

public class EstacionamentoService {

    public double calcularValor(double horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Tempo inválido");
        }

        if (horas <= 2) {
            return 12.0;
        }

        if (horas <= 5) {
            return 12.0 + ((horas - 2) * 4.0);
        }

        if (horas <= 12) {
            return 40.0;
        }

        return 60.0;
    }
}


package br.ufrn.dimap.hotel;

public class HotelReservaService {

    public double calcularValorHospedagem(int dias, boolean altaTemporada) {
        if (dias <= 0) {
            throw new IllegalArgumentException("Quantidade de dias inválida");
        }

        double diaria;
        if (dias <= 3) {
            diaria = 150.0;
        } else if (dias <= 7) {
            diaria = 130.0;
        } else {
            diaria = 100.0;
        }

        double total = dias * diaria;
        if (altaTemporada) {
            total *= 1.2;
        }

        return total;
    }
}


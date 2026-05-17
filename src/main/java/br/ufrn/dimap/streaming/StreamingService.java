package br.ufrn.dimap.streaming;

public class StreamingService {

    public double calcularCobranca(String plano, int telasSimultaneas) {
        if (telasSimultaneas <= 0) {
            throw new IllegalArgumentException("Quantidade de telas inválida");
        }
        if (plano == null) {
            throw new IllegalArgumentException("Plano inválido");
        }

        String normalizado = plano.trim().toUpperCase();
        return switch (normalizado) {
            case "BASICO" -> {
                if (telasSimultaneas > 1) {
                    throw new IllegalArgumentException("Telas excedem o permitido");
                }
                yield 19.90;
            }
            case "PADRAO" -> {
                if (telasSimultaneas > 2) {
                    throw new IllegalArgumentException("Telas excedem o permitido");
                }
                yield 29.90;
            }
            case "PREMIUM" -> {
                if (telasSimultaneas > 4) {
                    throw new IllegalArgumentException("Telas excedem o permitido");
                }
                yield 49.90;
            }
            default -> throw new IllegalArgumentException("Plano inválido");
        };
    }
}


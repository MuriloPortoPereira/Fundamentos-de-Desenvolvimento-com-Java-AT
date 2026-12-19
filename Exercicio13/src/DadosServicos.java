public record DadosServicos(
        String tipo,
        String nome,
        String descricao,
        int anoCriacao,
        String codigo,
        int duracaoMinutos,
        int maxVagas,
        int duracaoDiaria,
        int maxConjuntoCanil,
        int distanciaKm,
        int intervaloRetornoDias
) {
}
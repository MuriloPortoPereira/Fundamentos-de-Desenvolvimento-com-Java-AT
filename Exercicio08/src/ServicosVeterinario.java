public class ServicosVeterinario extends Servico{

    private int intervaloRetornoDias;

    public ServicosVeterinario(String nome, String descricao, int anoCriacao, String codigo, int intervaloRetornoDias) {
        super(nome, descricao, anoCriacao, codigo, Categoria.VETERINARIO);
        this.intervaloRetornoDias = intervaloRetornoDias;
    }

    public int getIntervaloRetornoDias() {
        return intervaloRetornoDias;
    }

    @Override
    public String regraAtendimento(){
        return "Consulta com retorno em " + intervaloRetornoDias + " dias";
    }
}

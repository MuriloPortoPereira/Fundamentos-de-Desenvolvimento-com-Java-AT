public class ServicosEstetica extends Servico{

    private int duracaoMinutos;

    public ServicosEstetica(String nome, String descricao, int anoCriacao, String codigo, int duracaoMinutos) {
        super(nome, descricao, anoCriacao, codigo, Categoria.ESTETICA);
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    @Override
    public String regraAtendimento() {
        return "Horario Reservado: " + duracaoMinutos + "min.";
    }
}



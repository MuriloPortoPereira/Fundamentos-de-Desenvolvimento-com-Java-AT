public class ServicosHospedagem  extends Servico{

    private int duracaoDiaria;

    public ServicosHospedagem(String nome, String descricao, int anoCriacao, String codigo, int duracaoDiaria) {
        super(nome, descricao, anoCriacao, codigo, Categoria.HOSPEDAGEM);
        this.duracaoDiaria = duracaoDiaria;
    }

    public int getDuracaoDiaria() {
        return duracaoDiaria;
    }

    @Override
    public String regraAtendimento(){
        return "Maximo de Diaria: " + duracaoDiaria + " dias";
    }
}

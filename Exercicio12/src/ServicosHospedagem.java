public class ServicosHospedagem  extends Servico implements Agendavel{

    private int maxConjuntoCanil;
    private int conjuntoLivre;
    private int duracaoDiaria;

    public ServicosHospedagem(String nome, String descricao, int anoCriacao, String codigo, int duracaoDiaria, int maxConjuntoCanil) {
        super(nome, descricao, anoCriacao, codigo, Categoria.HOSPEDAGEM);
        this.duracaoDiaria = duracaoDiaria;
        this.maxConjuntoCanil = maxConjuntoCanil;
        this.conjuntoLivre = maxConjuntoCanil;
    }

    public int getMaxConjuntoCanil() {
        return maxConjuntoCanil;
    }

    public int getConjuntoLivre() {
        return conjuntoLivre;
    }

    public int getDuracaoDiaria() {
        return duracaoDiaria;
    }

    @Override
    public String regraAtendimento(){

        return "Maximo de Diaria: " + duracaoDiaria + " dias";
    }

    @Override
    public boolean estarDisponivel() {
        if (maxConjuntoCanil < 1) {

            System.out.println("Invalido");
            return false;

        } else if (conjuntoLivre < 1) {

            System.out.println("Estamos Lotados");
            return false;

        } else  {

            return true;
        }

    }

    public void reservar() throws AtendimentoAgendadoException {

        if (conjuntoLivre < 1){
            throw new AtendimentoAgendadoException("Hospedagem Lotada: sem canis livres");
        } else {
            conjuntoLivre--;}
    }

    @Override
    public String situacao() {
        int ocupadas = maxConjuntoCanil - conjuntoLivre;
        return String.format("Hospedagem | Limite: %d | Em uso: %d | Livre: %d", maxConjuntoCanil, ocupadas, conjuntoLivre);
    }
}

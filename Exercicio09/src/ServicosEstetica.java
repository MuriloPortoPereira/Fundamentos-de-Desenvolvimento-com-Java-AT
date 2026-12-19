public class ServicosEstetica extends Servico implements Agendavel {

    private int maxVagas;
    private int vagasLivres;
    private int duracaoMinutos;

    public ServicosEstetica(String nome, String descricao, int anoCriacao, String codigo, int duracaoMinutos, int maxVagas) {
        super(nome, descricao, anoCriacao, codigo, Categoria.ESTETICA);
        this.duracaoMinutos = duracaoMinutos;
        this.maxVagas = maxVagas;
        this.vagasLivres = maxVagas;
    }

    public int getMaxVagas() {
        return maxVagas;
    }

    public int getVagasLivres() {
        return vagasLivres;
    }

    public int getDuracaoMinutos() {

        return duracaoMinutos;
    }

    public void reservar() throws AtendimentoAgendadoException {
        if (vagasLivres < 1) {
            throw new AtendimentoAgendadoException("Estetica Lotada: sem vagas livres");
        } else {
            vagasLivres--;
        }
    }

    @Override
    public String regraAtendimento() {

        return "Horario Reservado: " + duracaoMinutos + "min.";
    }

    @Override
    public boolean estarDisponivel() {
        if (vagasLivres < 1) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public String situacao() {
        int ocupadas = maxVagas - vagasLivres;
        return String.format("Estetica | Limite: %d | Em uso: %d | Livre: %d", maxVagas, ocupadas, vagasLivres);
    }
}



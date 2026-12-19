public interface Agendavel {
    public boolean estarDisponivel();

    default String situacao() {
        if (estarDisponivel()) {
            return "Atendimento Disponivel";
        } else {
            return "Sem Vagas";
        }
    }

}

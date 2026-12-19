public class ServicosOutro extends Servico{

    private int distanciaKm;

    public ServicosOutro(String nome, String descricao, int anoCriacao, String codigo, int distanciaKm) {
        super(nome, descricao, anoCriacao, codigo, Categoria.OUTRO);
        this.distanciaKm = distanciaKm;
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    @Override
    public String regraAtendimento(){
        return "Leva e traz ate " + distanciaKm + " km";
    }
}

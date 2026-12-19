public abstract class Servico {
    private String nome;
    private String descricao;
    private int anoCriacao;
    private String codigo;
    private Categoria categoria;

    public Servico(String nome, String descricao, int anoCriacao, String codigo, Categoria categoria) {
        this.nome = nome;
        this.descricao = descricao;
        this.anoCriacao = anoCriacao;
        this.codigo = codigo;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getAnoCriacao() {
        return anoCriacao;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean setAnoCriacao(int anoCriacao) {
        if (anoCriacao >= 2000 && anoCriacao <= 2026){
            this.anoCriacao = anoCriacao;
            return true;
        }else {
            return false;
        }
    }

    public String resumo(){
        return String.format("%-14s | %-34s | %4d | %-13s | %s",
                nome, descricao, anoCriacao, codigo, categoria);

        //return nome + " | " + descricao + " | " + anoCriacao + " | " + codigo + " | " + categoria;
    }

    public abstract String regraAtendimento();

}

public class Lanche {
    private int codigo;
    private String descricao;
    private float preco;
    private String caminho_imagem;

    public Lanche() {
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.caminho_imagem = caminho_imagem;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public String getCaminho_imagem() {
        return caminho_imagem;
    }

    public void setCaminho_imagem(String caminho_imagem) {
        this.caminho_imagem = caminho_imagem;
    }
}

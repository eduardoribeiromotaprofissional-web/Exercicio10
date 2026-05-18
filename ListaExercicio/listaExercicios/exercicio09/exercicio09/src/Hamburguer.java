public class Hamburguer {
    // Nome: Eduardo Ribeiro Mota
    // Matrícula: 1261947321

    public String nome;
    public String descricao;
    public double preco;

    public Hamburguer() {
    }

    public void exibir() {
        System.out.printf("Nome: %s", nome);
        System.out.printf("\nDescrição: %s", descricao);
        System.out.printf("\nPreço: R$ %.2f", preco);
    }
}

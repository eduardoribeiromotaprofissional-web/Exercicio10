public class App {
    // Nome: Eduardo Ribeiro Mota
    // Matrícula: 1261947321
    public static void main(String[] args) throws Exception {
        Produto produto1 = new Produto("Cerveja", 7.50, 100);
        produto1.vender(30);

        produto1.exibirInformacoes();
    }
}

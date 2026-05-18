public class App {
    // Nome: Eduardo Ribeiro Mota
    // Matrícula: 1261947321
    public static void main(String[] args) throws Exception {
        ContaBancaria conta = new ContaBancaria("Rafael", "0042-7", 2000);

        conta.depositar(1000);
        conta.sacar(1200);
        conta.exibirExtrato();
    }
}

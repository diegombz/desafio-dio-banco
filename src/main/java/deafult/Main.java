package deafult;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        cliente.setNome("Joao");

        Conta cc = new ContaCorrente(cliente);
        cc.depositar(100);

        cc.imprimirExtrato();

    }
}

package Atividade3;

public class Main {
    public static void main(String[] args) {
        Imprimivel recibo = new Recibo("Valor: R$ 100,00 - Cabo USB tipo C");
        Imprimivel relatorio = new Relatorio("Numero de vendas: 50 - Total: R$ 5000,00");

        recibo.imprimir();
        relatorio.imprimir();
    }
}

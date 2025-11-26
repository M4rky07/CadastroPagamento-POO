public class Principal {
    public static void main(String[] args) {

        
        CadastroPagamento cadastro = new CadastroPagamento();

        Pagamento p1 = new Pix("João", 100.0);
        Pagamento p2 = new Boleto("Maria", 200.0, "2538342478");
        Pagamento p3 = new CartaoDeCredito("Ana", 150.0, 3);

        cadastro.adicionar(p1);
        cadastro.adicionar(p2);
        cadastro.adicionar(p3);

        System.out.println(" PAGAMENTOS CADASTRADOS ");
        cadastro.imprimirPagamentos();

        
        double total = cadastro.calcularTotal();
        System.out.println("\nTOTAL PROCESSADO: R$ " + total);
    }
}

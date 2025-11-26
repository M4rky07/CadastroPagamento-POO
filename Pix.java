public class Pix extends Pagamento {
    public Pix(String nomeCliente, double valor){
        super(nomeCliente, valor);
    }

    @Override
    public double processarPagamento() {

        return getValor();
    }

     @Override
    public String toString() {
        return "Pix Cliente: " + getNomeCliente() + "  Valor: " + getValor();
    }


    
}

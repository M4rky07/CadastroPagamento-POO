public class CartaoDeCredito extends Pagamento {

    private int quantidadeParcelas;

    public CartaoDeCredito(String nomeCliente, double valor, int quantidadeParcelas){
        super(nomeCliente, valor);
        this.quantidadeParcelas = quantidadeParcelas;
    }

    @Override
    public double processarPagamento() {
        return getValor() + (getValor() * quantidadeParcelas / 100.0);
    }

    @Override
    public String toString() {
        return "CARTÃO  Cliente: " + getNomeCliente() + "  Valor: " + getValor() 
        + "  Parcelas: " + quantidadeParcelas;
    }
}

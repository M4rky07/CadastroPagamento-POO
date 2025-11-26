public class Boleto extends Pagamento {

    private String linhaDigitavel;

    public Boleto(String nomeCliente, double valor, String linhaDigitavel){
        super(nomeCliente, valor);
        this.linhaDigitavel = linhaDigitavel;
    }

    @Override
    public double processarPagamento() {
        return getValor() + (getValor() * 0.015);
    }

    @Override
    public String toString() {
        return "BOLETO Cliente: " + getNomeCliente() + "  Valor: " + getValor() + "  Linha: " + linhaDigitavel;
    }
}

public abstract class Pagamento {
    private String nomeCliente;
    private double valor;

    public Pagamento(String nomeCLiente, double valor){
        this. nomeCliente = nomeCLiente;
        this.valor = valor;
    }

    
    public String getNomeCliente() {
        return nomeCliente;
    }



    public double getValor() {
        return valor;
    }



    public abstract  double processarPagamento();

    public String toString() {
        return "Cliente: " + nomeCliente + ", Valor: " + valor;
    }

}
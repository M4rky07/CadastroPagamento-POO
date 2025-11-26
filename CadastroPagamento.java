public class CadastroPagamento {
    private Pagamento [] pagamentos;
    private int quantidade;

    public CadastroPagamento(){
        pagamentos = new Pagamento[20];
        this.quantidade = 0;
    }

    public void adicionar(Pagamento pagamento){
      if(quantidade < pagamentos.length){
           pagamentos[quantidade] = pagamento;
           quantidade++;
        }
    }

    public double calcularTotal(){
        double total = 0;
        for(int i = 0; i < quantidade; i++){
            total += pagamentos[i].processarPagamento();
        } return total;
    }

    public void imprimirPagamentos(){
        for(int i = 0; i < quantidade; i++){
            System.out.println(pagamentos[i].toString());

        }
    }
    


}

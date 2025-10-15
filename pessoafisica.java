package contas;

public class PessoaFisica{
  
  public static void main (String[] args){
    Conta cc1 new Conta();
    cc1.setCliente("Marcus Vinicius");
    cc1.setSaldo(100000);
    System.out.println("Cliente: " + cc1.getCliente()); //passado por encapsulamento
    cc1.exibirSaldo();
    cc1.sacar(1000);//metodo passado por parametro
    cc1.exibirSaldo()
    
    System.out.println("----------------")
    Conta cc2 new Conta();
    cc2.setCliente("Lord Marverick");
    cc2.setSaldo(1000000);
    System.out.println("Cliente: " + cc2.getCliente());//passado por encapsulamento
    cc2.exibirSaldo();
    cc2.depositar(5000); //metodo passado por parametro
    cc2.exibirSaldo();
    
    System.out.println("----------------") //passagem de parametro por objeto
    System.out.println("Transferência")
    System.out.println("Cliente:" + cc1.getCliente());
    System.out.println("Favorecido" + cc2.getCliente());
    cc1.transferir(cc2, 2000);
    System.out.println("");
    System.out.println("Cliente:" + cc2.getCliente());
    cc2.exibirSaldo();
    System.out.println("----------------") //metodo passado por retorno
    System.out.println("Relatório Gerencial");
    Conta gerente = new Conta();
    double relatorio = gerente.soma(cc1.getSaldo(), cc2.getSaldo());
    System.out.println("Saldo total nas contas: R$" +  relatorio);
  }
  
}
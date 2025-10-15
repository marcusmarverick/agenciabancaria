package contas;//classe modelo agencia bancaria

public class Contas{
  //atributos
  private String Cliente; //atributos modificaos com public, podem ser modificados com private ou protected
  public String getCliente(){//private usado para encapsulamento
  return Cliente;
  }
  public void setCliente(String cliente){
    this.Cliente = cliente;
  }
  private double saldo; //com private, acesso apenas na mesma classe 
  //construtor
  public double getSaldo(){//encapsulamento
    return saldo;
  }
  public void setSaldo(double saldo){
    this.saldo = saldo;
  }
  public Contas(){
    System.out.println("Agência 0261");
  }
  //metodos
  protected void exibirSaldo(){ //metodo sem parametro
    System.out.println("Saldo: R$ " + saldo);
  }
  
  void sacar(double valor){ //metodo com parametro visto apenas no package contas
    saldo -= valor; // 
    System.out.println("Debito: R$" + valor);
    
  }
  
  void depositar(double valor){ //metodo com parametro visto apenas no package contas
    saldo += valor; // 
    System.out.println("Crédito: R$" + valor);
    }
  
  void transferir(Contas destino, double valor){ //metodo passado por objeto
    this.sacar(valor); //referencia e acesso a todos os atributos da classe modelo
    destino.depositar(valor);
    System.out.println("Transferência: R$" + valor);
  }
  
  //metodo com retorno (não usa void)
  double soma(double cc1, double cc2){ //parametros
    double total = cc1 + cc2; //soma dos parametros 
    return total;
  }  
  
}
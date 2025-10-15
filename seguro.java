package seguros;

import Conta.Contas;

public class SeguroPessoaFisica extends ContaS{

 public static void main (String[] args){
    SeguroPessoaFisica cc3 new SeguroPessoaFisica();
    cc3.setCliente("Marcus Vinicius");
    cc3.setSaldo(90000);
    System.out.println("Cliente: " + cc3.cliente);
    cc3.exibirSaldo();
 }
}
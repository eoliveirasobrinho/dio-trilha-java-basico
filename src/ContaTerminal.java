import java.math.BigDecimal;
import java.util.Scanner;

public class ContaTerminal {

    String nomeCliente;
    String agencia;
    String conta;
    BigDecimal saldo;

    public ContaTerminal(String nomeCliente, String agencia, String conta, BigDecimal saldo) {
        this.nomeCliente = nomeCliente;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = saldo;
    }
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);
            System.out.println("Digite seu nome: ");
            String nomeCliente = input.nextLine();
            System.out.println("Digite seu agencia: ");
            String agencia = input.nextLine();
            System.out.println("Digite seu conta: ");
            String conta = input.nextLine();

            ContaTerminal contaTerminal = new ContaTerminal(nomeCliente, agencia, conta, BigDecimal.valueOf(237.48));

            System.out.println("Olá " + contaTerminal.getNomeCliente() + ", obrigado por criar uma conta em nosso banco, sua agência é: " + contaTerminal.getAgencia() + ", conta: " + contaTerminal.getConta() + " e seu saldo é : R$: " + contaTerminal.getSaldo() + " já está disponível para saque");
        }


    public String getNomeCliente() {
        return nomeCliente;
    }



    public String getAgencia() {
        return agencia;
    }



    public String getConta() {
        return conta;
    }


    public BigDecimal getSaldo() {
        return saldo;
    }
}

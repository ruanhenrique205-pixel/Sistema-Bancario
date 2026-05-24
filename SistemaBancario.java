import java.util.ArrayList;
import  java.util.Scanner;

public class SistemaBancario {
   private String nome;
    private int saldo;

    SistemaBancario(String n , int s){
        nome = n;
        saldo = s;

    }
    void setNome(String n ){
        nome = n;
    }

    String getNome(){
        return nome;
    }

    void setSaldo(int s){
        saldo = s;
    }

    int getSaldo(){
        return saldo;
    }
    void deposito(double valor){
        saldo += valor;
    }
    
    void saque(double valor){
        if (saldo>=valor) {
            saldo -=valor;
            System.out.println("saque realizado");

        } else {System.out.println("saldo insuficiente");
        }
    }

    void mostarConta(){
        System.out.println("NOME : " + nome);
        System.out.println("SALDO : " + saldo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<SistemaBancario> conta = new ArrayList<SistemaBancario>();
        
        System.out.println("digite seu nome :");
        String nome1 = sc.nextLine();

        System.out.println("seu saldo e :");
        int saldo1 = sc.nextInt();
        sc.nextLine();

         System.out.println("digite seu nome :");
         String nome2 = sc.nextLine();

          System.out.println("seu saldo e :");
          int saldo2 = sc.nextInt();
          sc.nextLine();


        System.out.println("digite seu nome :");
        String nome3 = sc.nextLine();

        System.out.println("seu saldo e :");
        int saldo3 = sc.nextInt();
        sc.nextLine();



        System.out.println("qual conta deseja acessar ? ");
        String contas = sc.nextLine();


        


        boolean contaCerta = false;

        conta.add(new SistemaBancario(nome1, saldo1));
        conta.add(new SistemaBancario(nome2, saldo2));
        conta.add(new SistemaBancario(nome3, saldo3));

        for(int i = 0; i<conta.size();i++){
            

            if (conta.get(i).getNome().equals(contas)) {

             System.out.println("1- SAQUE ");
             System.out.println("2- DEPOSITO");

             int opcao = sc.nextInt();


        
             if (opcao ==1) {
                System.out.println("1- SACAR");
                int saque = sc.nextInt();
                conta.get(i).saque(saque);
             }
             if (opcao ==2) {
                 System.out.println("2- DEPOSITO");
                 int deposito = sc.nextInt();

                 conta.get(i).deposito(deposito);
             }

              
                contaCerta = true;
                
            }
        }if (contaCerta == false) {
            System.out.println("conta nao encontrada");
        }

        for(int i = 0; i < conta.size() ; i++){
            conta.get(i).mostarConta();
        }
    }
}

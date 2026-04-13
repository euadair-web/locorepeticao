import java.util.Scanner;

public class Banco {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao = 0;

        do {
            System.out.println("     menu     ");
            System.out.println("1. ver saldo  ");
            System.out.println("2. Fazer deposito");
            System.out.println("3. Fazer pix  ");
            System.out.println("4. Ssir       ");


            System.out.print("Escolha uma opcao: ");
            opcao = sc.nextInt();

            if(opcao == 1) {
                System.out.println("Seu saldo é: 100,00");
            } else if (opcao == 2) {

                System.out.println("Deposito realizado com sucesso!");
            } else if (opcao == 3) {
                System.out.println("Pix realizado coom sucesso!");
                
            } else if (opcao ==4){
                System.out.println("Programa finalizado");
            } else {
                System.out.println("Opcao invalida");
            }

        } while (opcao != 4);


    }
}

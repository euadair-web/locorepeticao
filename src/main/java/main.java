public class main {
    static void main(String[] args) {

        //somar todos os numeros de 0 aa 10.

        int resultado = 0;
        int i;
        for(i=0; i <= 10; i = i + 1 ) {

            resultado = i + resultado;
        }

        System.out.println(resultado);


        int j = 0;
        while (j <= 10) {
            System.out.println("valor do j: " + j);



            j++; //j = j+1.

        }

        int k = 0;
        do {
            System.out.println("Valor do k: " + k);
            k++;
        } while (k <= 10);

    }
}

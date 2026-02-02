import com.orientacaoobjetos.entity.Carro;

import java.util.Scanner;

public class OrientecaoAObjetos {

    public static void main (String[] args) {


        Scanner scanner = new Scanner(System.in);

        double soma = 0;

        System.out.println("Digite a quantidade de carro (max 50) : ");
        int n = scanner.nextInt();
        scanner.nextLine();


        Carro[] vetor = new Carro[n];

        for (int i = 0; i < n; i++) {

            vetor[i] = new Carro();

            System.out.println("informe o modelo do carro: ");
            String modelo = scanner.nextLine();

            vetor[i].modelo = modelo;

            System.out.println("informe o preço do carro: ");
            double preco = scanner.nextDouble();
            scanner.nextLine();

            vetor[i].preco = preco;

            soma = soma + vetor[i].preco;
        }

        System.out.println("quantidade de carros: " + vetor.length);

        System.out.println("soma total dos preços: " + soma);

        for (int i=0;i < vetor.length;i++) {
            System.out.println("modelos: " + vetor[i].modelo);
        }

    }

}


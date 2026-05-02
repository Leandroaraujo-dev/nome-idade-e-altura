import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    int n, nmenores;
    double alturaTotal, alturaMedia, percentualMenores;

        System.out.println("Quantas pessoas são digitadas ?");
        n = sc.nextInt();

        String[] nomes = new String[n];
        int[] idades = new int[n];
        double[] alturas = new double[n];

        for(int i=0; i<n; i++){
            System.out.printf("Dados da %da pessoa\n", i + 1);
            System.out.print("Nome: ");
            nomes[i] = sc.next();
            System.out.print("Idade: ");
            idades[i] = sc.nextInt();
            System.out.print("altura: ");
            alturas[i] = sc.nextDouble();
        }
        nmenores = 0;
        alturaTotal = 0;
        for (int i=0; i<n; i++){
            if(idades[i] < 16){
                nmenores++;
            }
            alturaTotal = alturaTotal + alturas[i];
        }
        alturaMedia = alturaTotal /n;
        percentualMenores = ((double)nmenores/n)*100.0;
        System.out.printf("\nAltura media = %.2f\n", alturaMedia);
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%\n", percentualMenores);

        for (int i=0; i<n; i++){
            if (idades[i] < 16){
                System.out.printf("%s\n", nomes);
            }
        }


        sc.close();
    }
}

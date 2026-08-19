import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scr = new Scanner(System.in);

        int[] vetor = new int[3];

        for(int x = 0; x < 3; x++){
            int entrada = scr.nextInt();
            vetor[x] = entrada;
        }

        int maior = vetor[0];
        int menor = vetor[0];


        for(int x = 1; x < 3; x++){
            if (vetor[x] > maior){
                maior = vetor[x];
            }
            if (vetor[x] < menor){
                menor = vetor[x];
            }
        }

        System.out.println(maior + " é o maior número");
        System.out.println(menor + " é o menor número");

        if(vetor[1] < vetor[0] && vetor[0] < vetor[2]){
            System.out.println("X esta Dentro do Intervalo");
        }
        else {
            System.out.println("X esta fora do Intervalo");
        }

        if(vetor[0] % vetor[1] == 0 && vetor[0] % vetor[2] == 0){
            System.out.println("X é divisivel por Y e Z");
        }

        else if(vetor[0] % vetor[1] == 0){
            System.out.println("X é divisivel por Y");
        }

        else if(vetor[0] % vetor[2] == 0){
            System.out.println("X é divisível por Z");
        }

        else{
            System.out.println("X não é divisível por Y nem Z");
        }
    }
}

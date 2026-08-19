import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scr = new Scanner(System.in);

        int n = scr.nextInt();

        int[] pm = new int[n];
        int[] c = new int[n];
        int[] junto = new int[n];

        for(int x = 0; x < n; x++){
            System.out.println("Digite os alunos matriculados em programação modular:\nAluno "+(x+1)+":");
            pm[x] = scr.nextInt();
        }
        for(int x = 0; x < n; x++){
            System.out.println("Digite os alunos matriculados em cálculo:\nAluno "+(x+1)+":");
            c[x] = scr.nextInt();
        }

        System.out.println("Alunos matriculados em ambos:");

        for(int x = 0; x < n; x++){
            for(int j = 0; j < n; j++){
                if(pm[x] == c[j]){
                    junto[x] = pm[x];
                    System.out.println("Matricula " + pm[x]);
                }
            }
        }
    }
}

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scr = new Scanner(System.in);
        int x = scr.nextInt();

        int z = 1;

        for(x = x; x > 0; x--){
            z *= x;
        }
        System.out.println(z);
    }
}

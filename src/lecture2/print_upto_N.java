package lecture2;
import java.util.Scanner;
public class print_upto_N {
    public static void main(String[] args){
        System.out.println("enter the value of n:");

        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0; i<=n ; i++){
            System.out.println(i);
        }

    }
}

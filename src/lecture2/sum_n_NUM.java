package lecture2;

import java.util.Scanner;

public class sum_n_NUM {
    public static void main(String[] args){
        System.out.println("Enter the value of n:");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=0 ; i<=n ; i++){
            sum=sum+i;

        }
        System.out.println(sum);
    }
}

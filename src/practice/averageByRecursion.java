package practice;

public class averageByRecursion {

    static int average(int ...arr){
        int n = arr.length;
        int sum=0;
        for(int i=0 ; i<=n ; i++){
            sum=sum+i;
        }

        int averSum = sum/n;

        return averSum;
    }

    public static void main(String[] args) {

        System.out.println(average(1,3,4,5));
    }
}

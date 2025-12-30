package practice;

public class variableArguments {

    static int marks(int ...arr){
        int sum=0;
        for(int element : arr){
            sum=sum+element;

        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(marks(93,90,98,94,95));
    }
}

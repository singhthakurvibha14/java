package practice;

public class maxElementArr {
    public static void main(String[] args) {
        int max=0;
        int []arr={12,45,67,83,78,45};
        for(int element : arr){
            if(element>max){
                max=element;
            }

        }
        System.out.println("biggest number of array : "+ max);
    }
}

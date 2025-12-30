package practice;

public class FloatArrSum {
    public static void main(String[] args) {
        float []arr = {56.3f , 54.5f , 51.2f};
        float sum=0;
        for(float element:arr){

                sum=sum+element;
            }
            System.out.println("sum of float : " + sum);
        }
    }


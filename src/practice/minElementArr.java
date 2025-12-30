package practice;

public class minElementArr {
    public static void main(String[] args) {
        int min= Integer.MAX_VALUE;
        int []arr ={12,34,6,7,21,34,5,567,8};
        for(int element : arr){
            if(element<min){
               min=element;
            }
        }
        System.out.print("smallest element in array : " + min);
    }
}

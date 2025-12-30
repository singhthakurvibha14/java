package practice;

public class targetArr {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50};
        int target= 60;
        for(int element : arr){
            if(element==target){
                System.out.println("target is present in array");
            }
            else{
                System.out.println("not present in array");
            }
        }
    }
}

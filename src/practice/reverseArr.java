package practice;

public class reverseArr {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50};
        int l=arr.length;
        int n = Math.floorDiv(l,2);
        int temp;
        for (int i =0 ; n>i ; i++){

            // |a| |b| |temp|

            temp=arr[i];
            arr[i]=arr[l-1-i];
            arr[l-i-1]=temp;
        }
        for(int element:arr){
            System.out.print(element+" ");
        }
    }
}

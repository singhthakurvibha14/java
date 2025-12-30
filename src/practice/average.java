package practice;

public class average {
    public static void main(String[] args) {
        int [] marks={90 , 92 , 94 , 95 , 96};
        int sum=0;

        for(int element :marks){
          sum=sum+element;

        }
        System.out.println("the average of phyics : " + sum/marks.length);
    }
}

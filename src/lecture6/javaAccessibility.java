package lecture6;

public class javaAccessibility {
   static int a = 5; //instant variable
//write static before int so it can be accessed by inward function
    public static void main(){
       // javaAccessibility obj=new javaAccessibility();    //non static
        System.out.println(a);         //static

    }
}

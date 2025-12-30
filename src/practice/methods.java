package practice;

public class methods {

    static int logic(int x,int y){
        int z;
      if(x<y){
          z=x*y;
      }
      else{
          z=x+y;
      }
      return z;
    }

    public static void main(String[] args) {
        int a =5;
        int b = 7;
        int c;
        // obj methods = new obj;
        // obj.c=logic(a,b);
        c= logic (a,b);
        System.out.println(c);

    }
}

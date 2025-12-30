package practice;

interface bicycle{
     void applyBrake(int decrement);
     void speedDown(int increment);
}


class cycle implements bicycle{
    int speed =7;
   public void applyBrake (int decrement){
       speed=speed-decrement;
       System.out.println("speed kam h");
   }

   public void speedDown (int increment){
      speed = speed + increment;
   }
        }

public class interface_h {
    public static void main(String[] args) {
        cycle c1=new cycle();
        c1.applyBrake(2);

    }
}

package practice;

class circle {
    private int roll_no;
    private String name;


    public int getRoll_no() {
        return roll_no;
    }

    public void setRoll_no(int roll_no) {
        this.roll_no = roll_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}


    public class circleShape {

        public static void main(String[] args) {

            circle c1 = new circle();
            c1.setName("vibha");
            String s = c1.getName();
            System.out.println(s);

        }
    }


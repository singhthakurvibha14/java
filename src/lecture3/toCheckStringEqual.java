package lecture3;

public class toCheckStringEqual {
    public static void main(String[] args){
        //method 1
//        String str = "hello";
//        String str1 = "hello";
//
//        System.out.println(str==str1); //it compare the reference of string
//        System.out.println(str.equals(str1)); //it directly compare string

        //method 2
        String str = new String("hello");
        String str1 = new String("hello");
        System.out.println(str==str1);
        System.out.println(str.equals(str1));

    }
}

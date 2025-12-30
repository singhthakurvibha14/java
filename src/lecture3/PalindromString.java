package lecture3;

public class PalindromString {
    public static void main(String[] args){
        String a="aba";
        String b = "" ;
        for(int i=a.length()-1 ; i>=0 ; i--){
            b=b+a.charAt(i);   //jab bhi "+" operator lagate h too new string create hoti h
        }
        if(a.equals(b)){
            System.out.println("ji palindrom h");
        }
        else{
            System.out.println("ji palindrom nahi h");
        }
    }
}

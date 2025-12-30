package lecture4;

public class biggestLetter {
    public static void main(){
        String str = "java is powerfull";
        String a[]=str.split(" ");
        String max ="";

        for(String s : a){
            if (s.length()>max.length()){
                max=s;
            }
        }
        System.out.println(max);
    }
}

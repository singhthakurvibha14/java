package lecture20;

import java.io.*;

public class file_Operation {
    public static void main(String[] args) {

        try{

            File file = new File("homee.html");
            if(file.createNewFile()){
                System.out.println("doneee \n" + file.getName());
            }
            else{
                System.out.println("already have a file");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}

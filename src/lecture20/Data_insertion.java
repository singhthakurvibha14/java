package lecture20;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class Data_insertion {
    public static void main(String[] args) {
        createData();
        try{

            File file = new File("homei.html");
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
     static void createData(){
        try{
            FileWriter writer=new FileWriter("hoieeeee.html",true); //true likhne se new data add karga replace nahi
            writer.write("hello new file is created");
            writer.close();
        } catch (Exception e) {
            System.out.println(e);
        }

     }
}

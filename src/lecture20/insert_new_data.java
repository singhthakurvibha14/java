package lecture20;

import java.io.*;
public class insert_new_data {

    public static void main(String[] args) {
        createNewFile();
        createData();
        try {
            File file = new File("index.html");
            if (file.createNewFile()) {
                System.out.println("file created");
            } else {
                System.out.println("file already exits");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void createNewFile() {
        try {
            FileWriter writer = new FileWriter("index.htlm");
            writer.write("Here! new file is created");
            writer.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void createData() {
        try {
            FileWriter writer = new FileWriter("run.htlm");
            writer.write("Here! file is created");
            writer.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}

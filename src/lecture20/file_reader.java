package lecture20;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class file_reader {

    public static void main(String[] args) {
        createNewFile();
        createData();
       // readFileData();
        delete_file();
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

    static void readFileData() {
        try {
            FileReader reader = new FileReader("index.html");
            int ch;
            while ((ch = reader.read()) != 1) {
                System.out.println((char) ch);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void delete_file() {
        try {
            File file = new File("index.html");
            if (file.delete()) {
                System.out.println("deleteeee");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}




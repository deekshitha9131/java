import java.io.*;
public class ExceptionThrows {
    static void readFile() throws IOException{
        FileReader file = new FileReader("test.txt");
        System.out.println("File opened");
        file.close();
    }
    public static void main(String[] args){
        try{
            readFile();
        }
        catch(IOException e){
            System.out.println("File error handled");
        }
    }
}
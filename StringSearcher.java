import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StringSearcher{

    


    static void SearchPatternInFile(String pattern, String file){
        try{
            List<String> lines = Files.readAllLines(Path.of(file));
            boolean occured = false;

            for(String line : lines){
                if(line.contains(pattern)){
                    occured = true;
                    System.out.println(line);
                }
            } 

            if(!occured){
                System.out.println("No occurences of the pattern found");
                System.exit(1);
            }

        }catch(IOException e){
            System.out.println("Could not read file" + e);
            System.exit(1);
        }
    }



    public static void main(String[] args){
       if(args.length != 3){
            System.out.println("[USAGE]: <pattern> <file>");
            System.exit(1);
        } 
    
        switch(args[0]){
            case "search":
                SearchPatternInFile(args[1], args[2]);
            break;

            default:
            System.out.println("Unknown command");
            System.exit(1);
        } 
    }


}

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Search {
   
    public static void main(String[] args){
        // error message if wrong nbr of args
        if(args.length < 2 || args.length > 2){
            System.out.println("Error, wrong nbr of args");
            return;
        }

        String w = args[0];
        Path file = Path.of(args[1]);



        try {
            BufferedReader reader = Files.newBufferedReader(file);
            String line = reader.readLine();

            while(line != null){
                // to lowercase so letters size don't matter
                String lowLine = line.toLowerCase();
                if(lowLine.contains(w.toLowerCase())){
                    System.out.println(line);
                }

                line = reader.readLine();
            }

            reader.close();


        } catch (IOException e) {
            //error message for problems with reading the file
            System.out.println("Could not read file");
            e.printStackTrace();
        }




    }
    
}

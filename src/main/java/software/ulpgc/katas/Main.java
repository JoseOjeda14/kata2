package software.ulpgc.katas;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Main {
   static void main() throws IOException {

      File file = new File("texto.txt");

      try (InputStream is = new FileInputStream(file)){
         System.out.println(new String(is.readAllBytes()));
      }


      try (Reader reader = new FileReader(file)){
         System.out.println(reader.readAllAsString());
      }

      URL url = new URL("https://raw.githubusercontent.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning/refs/heads/main/Employee%20Dataset%20-%20TSV.txt");
      try (Reader reader = new InputStreamReader(url.openStream())){
         System.out.println(reader.readAllAsString());
      }

   }

}

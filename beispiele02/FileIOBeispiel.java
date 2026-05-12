package fp26.iobeispiele;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileIOBeispiel {
 public static void main(String argv[]) {
     inDateiSchreiben();
     ausDateiLesen();
     System.out.println();
     zeilenweiseAusDateiLesen();
 }

 static void inDateiSchreiben() {
   FileWriter fw;
     try {
         fw = new FileWriter("nachricht.txt");
         fw.write("Nix Neues");
         fw.close();
         } catch (IOException e) {
         System.out.println("Fehler beim Schreiben");
         }
    }

 static void ausDateiLesen() {
     FileReader fr=null;
     int c;
     // ohne try-with-ressources muss der Reader im Code
     // explizit geschlossen werden, auch im Fehlerfalle
     // am Ende mit finally
     try {
         fr = new FileReader("nachricht.txt");
         while ((c = fr.read()) != -1) {
             System.out.print((char) c);
         }
         fr.close();
     } catch (IOException e) {
         System.out.println("Fehler beim Einlesen");
     } finally { if (fr != null) { try { fr.close();
                                 } catch (IOException exp) {
                                    System.out.println(exp);
                     } } }
 }

  static void zeilenweiseAusDateiLesen() {
      String line;
      // Ressourcen, die die Schnittstelle AutoClosable implementieren,
      // werden automatisch geschlossen.
      try ( BufferedReader bf
                    = new BufferedReader(new FileReader("nachricht.txt"));
          )
      { while ((line = bf.readLine()) != null) {
          System.out.println(line); }
      } catch (IOException e) {
          System.out.println("Fehler beim Einlesen");
      }
   }
}

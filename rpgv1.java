import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class rpgv1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
      String[][] auswahl = {
              {"-1","0","","Du stehts in einer Bar!"},
              {"0","1","Geh in die Wildnis","Du bist in der Wildnis angekommen"},
              {"0", "2", "Trink ein Getränk", "Du lässt dir ein Getränk schmecken", "0"},
              {"1", "3", "Kämpf gegen das Monster", "Das Monster ist ein harter Gegner, aber du besiegst es.", "1"},
              {"1", "4", "Lauf vor dem Monster davon", "Du läufst wie ein Feigling zurück zur Bar.", "0"},
              {"0", "5", "Gehen Sie Toilette" , "Es gibt nie hier.","0"},
      };
      int aktuelleAuswahl = 0;
      String nachsteID= "";
      while (true) {
          boolean autoUbergang = !nachsteID.isEmpty();
          if (autoUbergang) {
              aktuelleAuswahl = Integer.parseInt(nachsteID);
              nachsteID = "";
          }
          String aktuelleText= "";
          for (String[] a : auswahl) {
              if (Integer.parseInt(a[1]) == aktuelleAuswahl){
                  aktuelleText = a[3];
              }
          }
          System.out.println(aktuelleText);
          System.out.println("----------------");

          ArrayList<Integer> list = new ArrayList<>();
          for (String[] a : auswahl) {
              if (Integer.parseInt(a[0]) == aktuelleAuswahl) {
                  System.out.println(a[2] + " (" + a[1] + ")");
                  list.add(Integer.parseInt(a[1]));
              }
          }
          System.out.println("----------------");
          int benutzerauswahl = -1;
          while (!list.contains(benutzerauswahl)){
              System.out.println("Was willst du als nachstes Tun??");
              if (sc.hasNextInt()){
                  benutzerauswahl = sc.nextInt();
              } else {
                  sc.next();
              }
          }aktuelleAuswahl=benutzerauswahl;
          String text = "";
          for (String[] a : auswahl){
              if (Integer.parseInt(a[1]) == benutzerauswahl) {
                  text = a[3];
                  if (a.length > 4 && !a[4].isEmpty()) {
                      nachsteID = a[4];
                  }
              }
          }
          System.out.println(text);
      }
    }
}

import java.text.DecimalFormat;
import java.util.*;
class Main {

    static ArrayList<Double> posten = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static DecimalFormat df = new DecimalFormat("0.00");

    public static void main(String[] args) {
        while(true) { // kopfgesteuerte Schleife - Prüfung findet am Anfang statt
           String input = sc.nextLine(); // Eingabe der User einfangen.
            if(input.isEmpty()) {
                printKassenZettel();
                break; // Bricht die Schleife ab - Falls die Eingabe leer ist
            }

            //System.out.println(input);
            //sum += Double.parseDouble(input);
            posten.add(Double.parseDouble(input)); // Explizite Typumwandlung von String zu Double
        }

        System.out.println("Programm wird beendet...");
    }

    static void printKassenZettel() {
        double sum = 0;
        for(Double p:posten) {
            System.out.println(df.format(p)); // Printet die einzelnen Posten
            sum += p;
        }
        System.out.println("-----");
        System.out.println(df.format(sum)+"€"); // Printet die Summe
    }

    
    
}

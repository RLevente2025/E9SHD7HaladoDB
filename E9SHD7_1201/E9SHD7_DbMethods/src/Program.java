public class Program {
    public static void main(String[] args) {
        ConsoleMethods cm = new ConsoleMethods();
        DbMethods.Register();
        while (true) {
            System.out.println("\nAUTÓ ADATBÁZIS ");
            System.out.println("1 - Új rekord beszúrás");
            System.out.println("2 - Ár módosítás rendszám alapján");
            System.out.println("3 - Törlés rendszám alapján");
            System.out.println("4 - Összes adat listázása");
            System.out.println("0 - Kilépés");
            int choice = cm.readInt("Választás:");
            switch (choice) {
                case 1:
                    String rendszam = cm.readString("Kérem a rendszámot:");
                    String tipus = cm.readString("Kérem a típust:");
                    String szin = cm.readString("Kérem a színt:");
                    int kor = cm.readInt("Kérem a kort:");
                    int ar = cm.readInt("Kérem az árat:");
                    String tulaj = cm.readString("Kérem a tulajdonost:");
                    DbMethods.Insert(rendszam, tipus, szin, kor, ar,
                            tulaj);
                    break;
                case 2:
                    String r2 = cm.readString("Kérem a rendszámot:");
                    int ujAr = cm.readInt("Kérem az új árat:");
                    DbMethods.UpdateData(r2, ujAr);
                    break;
                case 3:
                    String r3 = cm.readString("Kérem a rendszámot:");
                    DbMethods.DeleteData(r3);
                    break;
                case 4:
                    DbMethods.ReadAllData();
                    break;
                case 0:
                    System.out.println("Kilépés...");
                    return;
                default:
                    System.out.println("Érvénytelen választás!");
                    break;
            }
        }
    }
}
import java.util.Scanner;
public class ConsoleMethods {
    private final Scanner scanner = new Scanner(System.in);
    //A Scanner osztálynak meghívjuk a konstruktorát,
    // mely megkapja a System.in bemenetet - ez a billentyűzet
    //string-et kér a usertől
    public String readString(String message) //ez lesz a kiírt üzenet.
    {
        System.out.println(message);
        return scanner.nextLine().trim(); // teljes sort olvas be,
        eltávolitja a szóközöket
    }
    public int readInt(String message) {
        while (true) {
            System.out.println(message);
            String line = scanner.nextLine().trim();
            //beolvassa, amit a user beirt, és levágja a szóközöket
            try {
                return Integer.parseInt(line); //átalakitja számmá, ha nem
                szám - hibát dob
            } catch (NumberFormatException e) {
                System.out.println("Hibás szám, próbáld újra!");
            }
        }
    }
}
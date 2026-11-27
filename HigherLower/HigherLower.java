import java.util.Random;
import java.util.Scanner;

public class HigherLower {
    private static final Random RANDOM = new Random();


    public static void main(String[] args) {
        System.out.println("Higher / Lower - YouTube");
        System.out.println("Hat der naechste Kanal mehr oder weniger Abonnenten?");
        System.out.println("1: Mehr | 2: Weniger");

        try (Scanner eingabe = new Scanner(System.in)) {
            boolean usereingabeisrichtig = true;
            while (usereingabeisrichtig) {
                System.out.println("");
                System.out.println("-------------------");
                System.out.println("");
                // Erhalte zwei Youtuber zum Vergleichen
                var youtuberLinks = getRandomYoutuber();
                var youtuberRechts = getRandomYoutuber();

                while (youtuberRechts.getName().equals(youtuberLinks.getName())){
                    youtuberRechts = getRandomYoutuber();
                }

                System.out.print("Kanal Links: " + youtuberLinks.getName());
                System.out.println(" Abonnenten: " + youtuberLinks.getSubscribers());
                System.out.println("vs.");
                System.out.println("Kanal Rechts:" + youtuberRechts.getName());
                System.out.println("");

                System.out.print("Eingabe: ");
                var usereingabe = eingabe.nextInt();
                // Was hat der User ausgewaehlt
                boolean userHatMehrGewaehlt = usereingabe == 1;
                boolean userHatwenigerGewaehlt = usereingabe == 2;

                // Finde raus welcher Youtuber groesser ist
                boolean youtuberRechtsIstGroesser = youtuberRechts.getSubscribers() > youtuberLinks.getSubscribers();
                boolean youtuberLinksistGroesser = youtuberLinks.getSubscribers() > youtuberRechts.getSubscribers();

                System.out.println(" Abonnenten: " + youtuberRechts.getSubscribers());

                if (userHatMehrGewaehlt && youtuberRechtsIstGroesser) {
                    System.out.println("Success");
                }
                if (userHatMehrGewaehlt && youtuberLinksistGroesser) {
                    System.out.println("Fail");
                    usereingabeisrichtig=false;
                }
                if (userHatwenigerGewaehlt && youtuberLinksistGroesser) {
                    System.out.println("Success");
                }
                if (userHatwenigerGewaehlt && !youtuberLinksistGroesser) {
                    System.out.println("Fail");
                    usereingabeisrichtig=false;
                }
            }
        }
    }

    private static final Youtuber[] YOUTUBER = {
            new Youtuber("Zee TV", 18_752_951L),
            new Youtuber("T-Series", 61_196_302L),
            new Youtuber("Cocomelon - Nursery Rhymes", 19_238_251L),
            new Youtuber("SET India", 31_180_559L),
            new Youtuber("WWE", 32_852_346L),
            new Youtuber("Movieclips", 17_149_705L)
    };
    public static Youtuber getRandomYoutuber() {
        int index = RANDOM.nextInt(YOUTUBER.length);
        return YOUTUBER[index];
    }
}
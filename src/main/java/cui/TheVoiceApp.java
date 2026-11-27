package cui;

import domein.DomeinController;
import dto.ArtiestDTO;
import util.Stem;

import java.util.Scanner;

public class TheVoiceApp {
    private static final String[] MENU_OPTIES = {"Toon alle artiesten", "Toon alle artiesten met bepaalde stem",
            "Stel een battle duo samen", "Laat een artiest het team verlaten", "Toon winnaar", "Stoppen"};
    private final DomeinController dc;
    private final Scanner invoer;

    public TheVoiceApp(DomeinController dc) {
        this.dc = dc;
        this.invoer = new Scanner(System.in);
    }

    public void start() {
        toonMenu();
    }

    public void toonAlleArtiesten() {
        System.out.println("Overzicht alle artiesten:");
        for (Stem stem : Stem.values()) {
            toonArtiestenMetStem(stem);
        }
    }

    private void toonArtiestenMetStem(Stem stem) {
        System.out.println();
        ArtiestDTO[] artiesten = dc.geefArtiestenMetStem(stem);
        if (artiesten.length == 0)
            System.out.printf("Geen artiesten met %s stem in dit team.%n", stem.name().toLowerCase());
        else {
            System.out.printf("Artiesten met %s stem:%n", stem.name().toLowerCase());
            for (ArtiestDTO a : artiesten) {
                System.out.printf("- %s %s (%d jaar)%n", a.voornaam(), a.naam(), a.leeftijd());
            }
        }
    }

    private Stem geefStem() {
        System.out.println("Stemmen");
        int ordinaalwaarde = 1;
        for (Stem stem : Stem.values()) {
            System.out.printf("%d. %s%n", ordinaalwaarde++, stem.name());
        }
        int keuze;
        boolean geldigeKeuze;
        do {
            System.out.print("Voor welke stem wens je de artiesten te zien? ");
            keuze = invoer.nextInt();
            geldigeKeuze = keuze >= 1 && keuze <= Stem.values().length;
            if (!geldigeKeuze)
                System.out.printf("Keuze moet tussen 1 en %d liggen! Probeer opnieuw...%n", Stem.values().length);
        } while (!geldigeKeuze);
        invoer.nextLine();
        return Stem.values()[keuze - 1];
    }

    private void kiesEnToonBattleDuo() {
        ArtiestDTO[] duo = dc.geefWillekeurigBattleDuo();
        if (duo.length == 0)
            System.out.println("Onvoldoende artiesten om een battle duo te vormen...");
        else
            System.out.printf("De battle is tussen %s %s en %s %s!%n%n", duo[0].voornaam(), duo[0].naam(),
                    duo[1].voornaam(), duo[1].naam());
    }

    private void laatArtiestVertrekken() {
        System.out.print("Geef de naam van de artiest die het team moet verlaten > ");
        String naam = invoer.nextLine();
        dc.laatArtiestVertrekken(naam);
    }

    private void toonWinnaar() {
        ArtiestDTO winnaar = dc.geefWinnaar();
        if (winnaar == null)
            System.out.println("Er is nog geen winnaar gekend...");
        else
            System.out.printf("De winnaar is de %d-jarige %s %s!!!%n", winnaar.leeftijd(), winnaar.voornaam(),
                    winnaar.naam());
    }

    private void toonMenu() {
        int laatsteKeuze = MENU_OPTIES.length;
        int keuze = geefKeuze(laatsteKeuze);
        while (keuze != laatsteKeuze) {
            switch (keuze) {
                case 1 -> toonAlleArtiesten();
                case 2 -> toonArtiestenMetStem(geefStem());
                case 3 -> kiesEnToonBattleDuo();
                case 4 -> laatArtiestVertrekken();
                case 5 -> toonWinnaar();
            }
            keuze = geefKeuze(laatsteKeuze);
        }
    }

    private int geefKeuze(int bovengrens) {
        int keuze;
        boolean geldigeKeuze;
        do {
            String team = dc.geefTeamnaam();
            System.out.printf("%n%s%n%s%n", team, "=".repeat(team.length()));
            for (int i = 0; i < MENU_OPTIES.length; i++) {
                System.out.printf("%d. %s.%n", i + 1, MENU_OPTIES[i]);
            }
            System.out.printf("Geef je keuze in (1-%d): ", bovengrens);
            keuze = invoer.nextInt();
            geldigeKeuze = keuze >= 1 && keuze <= bovengrens;
            if (!geldigeKeuze)
                System.out.printf("Maak een geldige keuze (1-%d)...%n%n", MENU_OPTIES.length);
        } while (!geldigeKeuze);
        invoer.nextLine();
        System.out.println();
        return keuze;
    }

}
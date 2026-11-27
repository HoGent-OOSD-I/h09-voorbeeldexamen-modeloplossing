package domein;

import util.Stem;

import java.time.LocalDate;
import java.time.Period;

public class Artiest {
    private static final LocalDate MAX_GEBOORTEDATUM = LocalDate.of(2008, 1, 1);
    private static final int MIN_NAAM_VOORNAAM_LENGTE = 2;
    private String naam;
    private String voornaam;
    private final LocalDate geboortedatum;
    private final Stem stem;

    public Artiest(String voornaam, String naam, LocalDate geboortedatum, Stem stem) {
        setVoornaam(voornaam);
        setNaam(naam);
        controleerGeboortedatum(geboortedatum);
        if (stem == null)
            throw new IllegalArgumentException("De stem moet opgegeven worden");
        this.stem = stem;
        this.geboortedatum = geboortedatum;
    }

    public int geefLeeftijd() {
        return Period.between(geboortedatum, LocalDate.now()).getYears();
    }

    private void setVoornaam(String voornaam) {
        controleerNaamOfVoornaam(voornaam);
        this.voornaam = voornaam;
    }

    private void setNaam(String naam) {
        controleerNaamOfVoornaam(naam);
        this.naam = naam;
    }

    public String getNaam() {
        return naam;
    }

    public String getVoornaam() {
        return voornaam;
    }

    public Stem getStem() {
        return stem;
    }

    private void controleerNaamOfVoornaam(String naamOfVoornaam) {
        if (naamOfVoornaam == null || naamOfVoornaam.isBlank() || naamOfVoornaam.length() < MIN_NAAM_VOORNAAM_LENGTE)
            throw new IllegalArgumentException(String
                    .format("Naam en voornaam moeten beide minstens %d karakters bevatten", MIN_NAAM_VOORNAAM_LENGTE));
    }

    private void controleerGeboortedatum(LocalDate geboortedatum) {
        if (geboortedatum == null || !geboortedatum.isBefore(MAX_GEBOORTEDATUM))
            throw new IllegalArgumentException("Artiest is te jong!");
    }

}

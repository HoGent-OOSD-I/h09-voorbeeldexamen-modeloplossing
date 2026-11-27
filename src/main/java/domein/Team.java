package domein;

import util.Stem;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Artiest> artiesten;
    private String coachNaam;
    private String coachVoornaam;

    public Team(String coachVoornaam, String coachNaam, List<Artiest> artiesten) {
        this.setArtiesten(artiesten);
        this.setCoachVoornaam(coachVoornaam);
        this.coachNaam = coachNaam;
    }

    public Team(String coachVoornaam, List<Artiest> artiesten) {
        this(coachVoornaam, null, artiesten);
    }

    public Artiest geefWinnaar() {
        return artiesten.size() == 1 ? artiesten.getFirst() : null;
    }

    public void laatArtiestVertrekken(String naam) {
        if (artiesten.size() == 1)
            return;
        for (int i = artiesten.size() - 1; i >= 0; i--) {
            if (artiesten.get(i).getNaam().equals(naam)) {
                artiesten.remove(i);
                return;
            }
        }
    }

    public Artiest[] geefWillekeurigBattleDuo() {
        if (artiesten.size() < 2)
            return new Artiest[0];
        SecureRandom sr = new SecureRandom();
        int indexArtiest1 = sr.nextInt(artiesten.size());
        int indexArtiest2 = sr.nextInt(artiesten.size() - 1);
        if (indexArtiest2 >= indexArtiest1)
            indexArtiest2++;
        return new Artiest[]{artiesten.get(indexArtiest1), artiesten.get(indexArtiest2)};
    }

    public List<Artiest> geefArtiestenMetStem(Stem stem) {
        List<Artiest> artiestenMetOpgegevenStem = new ArrayList<>();
        for (Artiest artiest : artiesten) {
            if (artiest.getStem() == stem)
                artiestenMetOpgegevenStem.add(artiest);
        }
        return artiestenMetOpgegevenStem;
    }

    @Override
    public String toString() {
        return String.format("%s %S %S", getClass().getSimpleName(), coachVoornaam, coachNaam != null ? coachNaam : "");
    }

    public List<Artiest> getArtiesten() {
        return List.copyOf(artiesten);
    }

    private void setArtiesten(List<Artiest> artiesten) {
        if (artiesten == null || artiesten.size() < 5)
            throw new IllegalArgumentException("Een team moet minstens 5 artiesten hebben");
        this.artiesten = new ArrayList<>(artiesten);
    }

    private void setCoachVoornaam(String coachVoornaam) {
        if (coachVoornaam == null || coachVoornaam.isBlank())
            throw new IllegalArgumentException("De voornaam van de coach moet opgegeven worden");
        this.coachVoornaam = coachVoornaam;
    }
}

package domein;

import dto.ArtiestDTO;
import util.Stem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DomeinController {
    private final ArtiestRepository artiestRepo;
    private Team team;

    public DomeinController() {
        artiestRepo = new ArtiestRepository();
        team = new Team("Natalia", new ArrayList<>(artiestRepo.getArtiesten()));
    }

    public void laatArtiestVertrekken(String naam) {
        team.laatArtiestVertrekken(naam);
    }

    public String geefTeamnaam() {
        return team.toString();
    }

    public ArtiestDTO[] geefArtiestenMetStem(Stem stem) {
        return maakDTOs(team.geefArtiestenMetStem(stem));
    }

    public ArtiestDTO geefWinnaar() {
        Artiest winnaar = team.geefWinnaar();
        return winnaar == null ? null
                : new ArtiestDTO(winnaar.getVoornaam(), winnaar.getNaam(), winnaar.geefLeeftijd(), winnaar.getStem());
    }

    public ArtiestDTO[] geefWillekeurigBattleDuo() {
        return maakDTOs(Arrays.asList(team.geefWillekeurigBattleDuo()));
    }

    private ArtiestDTO[] maakDTOs(List<Artiest> artiesten) {
        ArtiestDTO[] artiestDTOs = new ArtiestDTO[artiesten.size()];
        int index = 0;
        for (Artiest a : artiesten) {
            artiestDTOs[index] = new ArtiestDTO(a.getVoornaam(), a.getNaam(), a.geefLeeftijd(), a.getStem());
            index++;
        }
        return artiestDTOs;
    }
}

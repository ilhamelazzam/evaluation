package ma.projet.classes;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@NamedNativeQuery(
        name = "Femme.enfantCountBetween",
        query = "select count(*) from Mariage m where m.femme_id = :fid and m.dateDebut between :start and :end",
        resultClass = Long.class
)
@NamedQuery(
        name = "Femme.marriedTwice",
        query = "select f from Femme f where size(f.mariages) >= 2"
)
public class Femme extends Personne {

    @OneToMany(mappedBy = "femme", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mariage> mariages = new ArrayList<>();

    public List<Mariage> getMariages() {
        return mariages;
    }
}

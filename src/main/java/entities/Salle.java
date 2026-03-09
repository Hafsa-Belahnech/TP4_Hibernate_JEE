package entities;

import java.util.List;
import javax.persistence.*;

@Entity
//nom de la table nommée
@Table(name = "salles")
public class Salle {
//les annotations JPA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    // Constructeurs vide et rempli

    //public Salle(){}

    public Salle(String code) {
        this.code = code;
    }

    public Salle() {

    }
//getters & setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<Machine> getMachines() {
        return machines;
    }

    public void setMachines(List<Machine> machines) {
        this.machines = machines;
    }
}

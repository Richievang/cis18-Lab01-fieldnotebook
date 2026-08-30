import java.time.LocalDate;

public class TreeSighting extends Sighting {
    private double heightM;

    public TreeSighting(String species, int count, LocalDate when) {
        this(species, count, when, 0.0, "");
    }
    public TreeSighting(String species, int count, LocalDate when, double heightM){
        this(species, count, when, heightM, "");
    }

    public TreeSighting(String species, int count, LocalDate when, double heightM, String notes) {
        super(species, count, when, notes);
        this.heightM = heightM;
    }

    public String describe() {

        return String.format("%d %s, %fm tall, on %s", count, species,heightM, when);
    }

}

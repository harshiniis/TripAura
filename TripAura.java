import java.util.Scanner;
import java.io.Serializable;

public class TripAura implements Serializable {

    private int destinationId;
    private String destinationName;
    private String location;
    private String category;
    private String description;

    public TripAura() {}

    public TripAura(int id, String name,
                    String location, String category,
                    String description) {

        this.destinationId = id;
        this.destinationName = name;
        this.location = location;
        this.category = category;
        this.description = description;
    }

    // Getter methods
    public int getDestinationId() {
        return destinationId;
    }

    public String getDestinationName() {
        return destinationName;
    }

    public String getLocation() {
        return location;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    // Setter methods
    public void setDestinationName(String name) {
        this.destinationName = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString(){
   return destinationId + " " +destinationName + " " +location + " " +category+ " " +description;
}
}
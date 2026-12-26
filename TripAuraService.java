import java.util.List;

public class TripAuraService {

    private final FileRepository repo = new FileRepository();

    // Add destination
    public void add(TripAura t) {

        List<TripAura> exists = repo.load();

        if (isExists(t.getDestinationId())) {
            System.out.println("ID already exists");
            return;
        }

        exists.add(t);
        repo.save(exists);

        System.out.println("Destination added successfully");
    }

    // View destinations
    public void view() {

        List<TripAura> exists = repo.load();

        exists.forEach(each -> System.out.println(each));
    }

    // Update all details
    public void updateAll(int id, String name,String location, String category,String description) {

        List<TripAura> exists = repo.load();

        for (TripAura each : exists) {

            if (each.getDestinationId() == id) {

                each.setDestinationName(name);
                each.setLocation(location);
                each.setCategory(category);
                each.setDescription(description);

                repo.save(exists);

                System.out.println("All details updated");
                return;
            }
        }

        System.out.println("ID doesn't exist");
    }

    // Update specific detail
    public void updateSpecific(int id, String field, String value) {

        List<TripAura> exists = repo.load();

        for (TripAura each : exists) {

            if (each.getDestinationId() == id) {

                switch (field.toLowerCase()) {

                    case "name":
                        each.setDestinationName(value);
                        break;

                    case "location":
                        each.setLocation(value);
                        break;

                    case "category":
                        each.setCategory(value);
                        break;

                    case "description":
                        each.setDescription(value);
                        break;

                    default:
                        System.out.println("Invalid field");
                        return;
                }

                repo.save(exists);

                System.out.println("Specific detail updated");
                return;
            }
        }

        System.out.println("ID doesn't exist");
    }

    // Delete destination
    public void delete(int id) {

        List<TripAura> exists = repo.load();

        boolean removed = exists.removeIf(
            each -> each.getDestinationId() == id
        );

        if (removed) {
            repo.save(exists);
            System.out.println("Destination deleted");
        } else {
            System.out.println("ID doesn't exist");
        }
    }

    // Check ID
    public boolean isExists(int id) {

        List<TripAura> exists = repo.load();

        for (TripAura each : exists) {

            if (each.getDestinationId() == id) {
                return true;
            }
        }

        return false;
    }
}
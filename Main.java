import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TripAuraService service = new TripAuraService();
        Scanner scan = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Welcome to TripAura =====");
            System.out.println("1. Add Destination");
            System.out.println("2. View Destinations");
            System.out.println("3. Update All Details");
            System.out.println("4. Update Specific Detail");
            System.out.println("5. Delete Destination");
            

            System.out.print("Enter your choice: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter destination ID: ");
                    int id = scan.nextInt();
                    scan.nextLine();

                    System.out.print("Enter destination name: ");
                    String name = scan.nextLine();

                    System.out.print("Enter location: ");
                    String location = scan.nextLine();

                    System.out.print("Enter category: ");
                    String category = scan.nextLine();

                    System.out.print("Enter description: ");
                    String description = scan.nextLine();

                    TripAura dest = new TripAura(id, name, location, category, description);

                    service.add(dest);
                    break;

                case 2:
                    service.view();
                    break;

                case 3:
                    System.out.print("Enter destination ID: ");
                    int updateId = scan.nextInt();
                    scan.nextLine();

                    System.out.print("Enter new destination name: ");
                    String newName = scan.nextLine();

                    System.out.print("Enter new location: ");
                    String newLocation = scan.nextLine();

                    System.out.print("Enter new category: ");
                    String newCategory = scan.nextLine();

                    System.out.print("Enter new description: ");
                    String newDescription = scan.nextLine();

                    service.updateAll(updateId, newName, newLocation,newCategory, newDescription);
                    break;

                case 4:
                    System.out.print("Enter destination ID: ");
                    int specificId = scan.nextInt();
                    scan.nextLine();

                    System.out.println("Select field to update:");
                    System.out.println("1. Name");
                    System.out.println("2. Location");
                    System.out.println("3. Category");
                    System.out.println("4. Description");

                    int fieldChoice = scan.nextInt();
                    scan.nextLine();

                    String field = "";

                    switch (fieldChoice) {
                        case 1: field = "name"; break;
                        case 2: field = "location"; break;
                        case 3: field = "category"; break;
                        case 4: field = "description"; break;
                        default:
                            System.out.println("Invalid choice");
                            break;
                    }

                    if (!field.isEmpty()) {
                        System.out.print("Enter new value: ");
                        String value = scan.nextLine();

                        service.updateSpecific(
                            specificId, field, value
                        );
                    }
                    break;

                case 5:
                    System.out.print("Enter destination ID to delete: ");
                    int deleteId = scan.nextInt();
                    scan.nextLine();

                    service.delete(deleteId);
                    break;

                default:
                    System.out.println("Invalid choice,Thanks for using TripAura!");
            }

        } while (choice != 6);

        scan.close();
    }
}
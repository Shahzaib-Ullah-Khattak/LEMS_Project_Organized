import java.util.Scanner;

class AdminPortal {

    private EquipmentAVL equipmentTree;
    private StudentBST studentTree;
    private RequestHeap requestHeap;
    private java.util.Scanner input;

    private String[] adminUsernames = {"safdar", "faryal", "shahzaib"};
    private String[] adminPasswords = {"0169", "0170", "0182"};

    public AdminPortal(
        EquipmentAVL equipmentTree,
        StudentBST studentTree,
        RequestHeap requestHeap,
        java.util.Scanner input
    ) {
        this.equipmentTree = equipmentTree;
        this.studentTree = studentTree;
        this.requestHeap = requestHeap;
        this.input = input;
    }

    public void run() {

        System.out.println("\n===== ADMIN LOGIN =====");
        System.out.print("Enter Admin Username: ");
        String username = input.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = input.nextLine();

        boolean validAdmin = false;
        for (int i = 0; i < adminUsernames.length; i++) {
            if (username.equals(adminUsernames[i])
                    && password.equals(adminPasswords[i])) {
                validAdmin = true;
                break;
            }
        }

        if (!validAdmin) {
            System.out.println("Invalid Admin Username or Password!");
            return;
        }

        System.out.println("\nAdmin Login Successful!");

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("          ADMIN PORTAL");
            System.out.println("====================================");
            System.out.println("1. Add Equipment");
            System.out.println("2. Search Equipment by ID");
            System.out.println("3. Search Equipment by Name");
            System.out.println("4. View All Equipment");
            System.out.println("5. Update Equipment");
            System.out.println("6. View Students");
            System.out.println("7. View Borrowing Requests");
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            choice = readInteger();

            switch (choice) {
                case 1:
                    addEquipment();
                    break;
                case 2:
                    searchEquipmentByID();
                    break;
                case 3:
                    searchEquipmentByName();
                    break;
                case 4:
                    viewAllEquipment();
                    break;
                case 5:
                    updateEquipment();
                    break;
                case 6:
                    viewStudents();
                    break;
                case 7:
                    viewRequests();
                    break;
                case 0:
                    System.out.println("Returning to the Main Menu and logout from Admin portal ");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    private int readInteger() {
        while (!input.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            input.nextLine();
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    private void addEquipment() {
        System.out.println("\n ADD NEW EQUIPMENT ");

        System.out.print("Enter Equipment ID: ");
        int id = readInteger();

        Equipment existing = equipmentTree.searchByID(id);
        if (existing != null) {
            System.out.println("Equipment with this ID already exists!");
            return;
        }

        System.out.print("Enter Equipment Name: ");
        String name = input.nextLine();

        System.out.print("Enter Category: ");
        String category = input.nextLine();

        System.out.print("Enter Total Quantity: ");
        int totalQuantity = readInteger();

        System.out.print("Enter Available Quantity: ");
        int availableQuantity = readInteger();

        if (totalQuantity < 0
                || availableQuantity < 0
                || availableQuantity > totalQuantity) {
            System.out.println("Invalid quantity!");
            return;
        }

        System.out.print("Enter Condition: ");
        String condition = input.nextLine().toUpperCase();

        System.out.print("Enter Location: ");
        String location = input.nextLine();

        System.out.print("Enter Description: ");
        String description = input.nextLine();

        Equipment equipment = new Equipment(
            id,
            name,
            category,
            totalQuantity,
            availableQuantity,
            condition,
            location,
            description
        );

        equipmentTree.insert(equipment);

        // save equipment data in database,,=== change 08 ====

        EquipmentDatabase.addEquipment(equipment);
        ActivityDatabase.addActivity(
            "Admin added equipment: " + equipment.name + " (ID: " + equipment.id + ")",
            "Admin"
        );

        System.out.println("\nEquipment added successfully!");
        System.out.println("Equipment ID: " + id);
        System.out.println("Equipment Name: " + name);
    }

    private void searchEquipmentByID() {
        System.out.println("\n===== SEARCH EQUIPMENT =====");
        System.out.print("Enter Equipment ID: ");
        int id = readInteger();

        Equipment equipment = equipmentTree.searchByID(id);
        if (equipment == null) {
            System.out.println("Equipment not found!");
        } else {
            System.out.println("\nEquipment Found:");
            equipment.display();
        }
    }

    private void searchEquipmentByName() {
        System.out.println("\n===== SEARCH EQUIPMENT BY NAME =====");
        System.out.print("Enter Equipment Name: ");
        String name = input.nextLine();

        boolean found = equipmentTree.searchByName(name);
        if (!found) {
            System.out.println("No equipment found with this name.");
        }
    }

    private void viewAllEquipment() {
        System.out.println("\n===== ALL EQUIPMENT =====");
        displayAllEquipment(equipmentTree.root);
    }

    private void displayAllEquipment(EquipmentNode node) {
        if (node == null) {
            return;
        }
        displayAllEquipment(node.left);
        node.data.display();
        displayAllEquipment(node.right);
    }

    private void updateEquipment() {
        System.out.println("\n===== UPDATE EQUIPMENT =====");
        System.out.print("Enter Equipment ID: ");
        int id = readInteger();

        Equipment equipment = equipmentTree.searchByID(id);
        if (equipment == null) {
            System.out.println("Equipment not found!");
            return;
        }

        System.out.println("\n===== CURRENT INFORMATION =====");
        equipment.display();

        System.out.println("\n===== ENTER NEW INFORMATION =====");

        System.out.print("Enter New Name: ");
        String name = input.nextLine();

        System.out.print("Enter New Category: ");
        String category = input.nextLine();

        System.out.print("Enter New Total Quantity: ");
        int totalQuantity = readInteger();

        System.out.print("Enter New Available Quantity: ");
        int availableQuantity = readInteger();

        if (totalQuantity < 0
                || availableQuantity < 0
                || availableQuantity > totalQuantity) {
            System.out.println("Invalid quantity!");
            return;
        }

        System.out.print("Enter New Condition: ");
        String condition = input.nextLine().toUpperCase();

        System.out.print("Enter New Location: ");
        String location = input.nextLine();

        System.out.print("Enter New Description: ");
        String description = input.nextLine();

        equipment.name = name;
        equipment.category = category;
        equipment.totalQuantity = totalQuantity;
        equipment.availableQuantity = availableQuantity;
        equipment.condition = condition;
        equipment.location = location;
        equipment.description = description;

         // Update equipment in MySQL
        EquipmentDatabase.updateEquipment(equipment);

        System.out.println("\nEquipment updated successfully!");
    }

    private void viewStudents() {
        System.out.println("\n===== REGISTERED STUDENTS =====");

        if (studentTree.root == null) {
            System.out.println("No students registered!");
            return;
        }

        displayStudents(studentTree.root);
    }

    private void displayStudents(StudentNode node) {
        if (node == null) {
            return;
        }

        displayStudents(node.left);

        System.out.println("--------------------------------");
        System.out.println("Student ID: " + node.data.id);
        System.out.println("Student Name: " + node.data.name);
        System.out.println("Student Email: " + node.data.email);

        displayStudents(node.right);
    }

    private void viewRequests() {
        System.out.println("\n===== BORROWING REQUESTS =====");

        if (requestHeap.root == null) {
            System.out.println("No borrowing requests!");
            return;
        }

        displayRequests(requestHeap.root);
    }

    private void displayRequests(HeapNode node) {
        if (node == null) {
            return;
        }

        node.data.display();
        displayRequests(node.left);
        displayRequests(node.right);
    }
}

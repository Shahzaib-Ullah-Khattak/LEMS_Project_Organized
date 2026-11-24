import java.util.Scanner;

class LabAssistantPortal {
    private EquipmentAVL equipmentTree;
    private RequestHeap requestHeap;
    private java.util.Scanner input;
    // A simple array is enough for keeping a small activity history.
    private String[] activityHistory = new String[100];
    private int historyCount = 0;
    public LabAssistantPortal(EquipmentAVL equipmentTree,
                              RequestHeap requestHeap,
                              java.util.Scanner input) {
        this.equipmentTree = equipmentTree;
        this.requestHeap = requestHeap;
        this.input = input;
    }
    public void run() {
        int choice;
        do {
            System.out.println("\n===== LAB ASSISTANT PORTAL =====");
            System.out.println("1. View all borrowing requests");
            System.out.println("2. View pending requests");
            System.out.println("3. Search request by ID");
            System.out.println("4. View requests by priority (Heap)");
            System.out.println("5. Approve request");
            System.out.println("6. Reject request");
            System.out.println("7. View equipment");
            System.out.println("8. Issue approved request");
            System.out.println("9. View activity history");
            System.out.println("0. Back to main menu");
            System.out.print("Enter choice: ");
            choice = readInteger();
            switch (choice) {
                case 1:
                    System.out.println("\n===== ALL BORROWING REQUESTS =====");
                    displayAllRequests(requestHeap.root);
                    break;
                case 2:
                    System.out.println("\n===== PENDING REQUESTS =====");
                    displayRequestsByStatus(requestHeap.root, "PENDING");
                    break;
                case 3:
                    searchRequest();
                    break;
                case 4:
                    System.out.println("\n===== REQUESTS IN PRIORITY HEAP =====");
                    requestHeap.displayAll();
                    System.out.println("Note: The heap displays higher-priority requests above lower-priority ones.");
                    break;
                case 5:
                    System.out.print("Enter Request ID: ");
                    approveRequest(readInteger());
                    break;
                case 6:
                    System.out.print("Enter Request ID: ");
                    int requestId = readInteger();
                    System.out.print("Enter reason for rejection: ");
                    String reason = input.nextLine().trim();
                    rejectRequest(requestId, reason);
                    break;
                case 7:
                    System.out.println("\n===== EQUIPMENT DETAILS =====");
                    displayEquipment(equipmentTree.root);
                    break;
                case 8:
                    System.out.print("Enter approved Request ID: ");
                    issueApprovedRequest(readInteger());
                    break;
                case 9:
                    displayActivityHistory();
                    break;
                case 0:
                    System.out.println("Returning to the main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }
    // Searches the existing heap. It does not create copies of requests.
    public BorrowRequest searchRequestById(int requestId) {
        return searchRequestRecursive(requestHeap.root, requestId);
    }
    private BorrowRequest searchRequestRecursive(HeapNode node, int requestId) {
        if (node == null) {
            return null;
        }
        if (node.data.requestId == requestId) {
            return node.data;
        }
        BorrowRequest found = searchRequestRecursive(node.left, requestId);
        if (found != null) {
            return found;
        }
        return searchRequestRecursive(node.right, requestId);
    }
    private void displayAllRequests(HeapNode node) {
        if (node == null) {
            return;
        }
        node.data.display();
        displayAllRequests(node.left);
        displayAllRequests(node.right);
    }
    private void displayRequestsByStatus(HeapNode node, String status) {
        if (node == null) {
            return;
        }
        if (node.data.status.equalsIgnoreCase(status)) {
            node.data.display();
        }
        displayRequestsByStatus(node.left, status);
        displayRequestsByStatus(node.right, status);
    }
    public boolean approveRequest(int requestId) {
        BorrowRequest request = searchRequestById(requestId);
        if (request == null) {
            System.out.println("Request not found.");
            return false;
        }
        if (!request.status.equalsIgnoreCase("PENDING")) {
            System.out.println("Only pending requests can be approved.");
            return false;
        }

    // =====change 04 ========
        request.status = "APPROVED";
        BorrowRequestDatabase.updateStatus(requestId, "APPROVED");

        addActivity("Request " + requestId + " from " + request.student.name + " was approved.");
        System.out.println("Request approved successfully.");
        return true;
    }
    public boolean rejectRequest(int requestId, String reason) {
        BorrowRequest request = searchRequestById(requestId);
        if (request == null) {
            System.out.println("Request not found.");
            return false;
        }
        if (!request.status.equalsIgnoreCase("PENDING")) {
            System.out.println("Only pending requests can be rejected.");
            return false;
        }
        if (reason == null || reason.trim().isEmpty()) {
            System.out.println("Please provide a reason for rejection.");
            return false;
        }

        //======change 05 =====
        request.status = "REJECTED";
        BorrowRequestDatabase.updateStatus(requestId, "REJECTED");

        addActivity("Request " + requestId + " from " + request.student.name
                + " was rejected. Reason: " + reason);
        System.out.println("Request rejected successfully.");
        return true;
    }
    public boolean issueApprovedRequest(int requestId) {
        BorrowRequest request = searchRequestById(requestId);
        if (request == null) {
            System.out.println("Request not found.");
            return false;
        }
        if (!request.status.equalsIgnoreCase("APPROVED")) {
            System.out.println("Only approved requests can be issued.");
            return false;
        }
        // The request already holds the shared Equipment object.
        Equipment equipment = equipmentTree.searchByID(request.equipment.id);
        if (equipment == null) {
            System.out.println("Equipment record not found.");
            return false;
        }
        if (!equipment.isIssuable()) {
            System.out.println("This equipment is not in an issuable condition.");
            return false;
        }
        if (equipment.availableQuantity <= 0) {
            System.out.println("No available quantity for this equipment.");
            return false;
        }
        equipment.availableQuantity--;

        //=====change 06 ====
        request.status = "BORROWED";
        BorrowRequestDatabase.updateStatus(requestId, "BORROWED");

        addActivity("Equipment " + equipment.name + " (ID: " + equipment.id
                + ") was issued to " + request.student.name
                + " against request " + requestId + ".");

        System.out.println("Equipment issued successfully.");
        return true;
    }
    private void searchRequest() {
        System.out.print("Enter Request ID: ");
        int id = readInteger();
        BorrowRequest request = searchRequestById(id);
        if (request == null) {
            System.out.println("Request not found.");
        } else {
            request.display();
        }
    }
    private void displayEquipment(EquipmentNode node) {
        if (node == null) {
            return;
        }
        displayEquipment(node.left);
        node.data.display();
        displayEquipment(node.right);
    }

    // ======change 07 ======
    private void addActivity(String activity) { 

    if (historyCount < activityHistory.length) {
        activityHistory[historyCount] = activity;
        historyCount++;
    }

    // Save activity permanently in MySQL
    ActivityDatabase.addActivity(
        activity,
        "Lab Assistant"
    );
}

    private void displayActivityHistory() {
        System.out.println("\n===== ACTIVITY HISTORY =====");
        if (historyCount == 0) {
            System.out.println("No activity recorded yet.");
            return;
        }
        for (int i = 0; i < historyCount; i++) {
            System.out.println((i + 1) + ". " + activityHistory[i]);
        }
    }
    private int readInteger() {
        while (!input.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            input.nextLine();
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }
}


// ============================================================
//            - ADMIN PORTAL
// ============================================================

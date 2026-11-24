class Student {
    String id;
    String name;
    String email;
    String password;
    StudentRequestList requests;
    PenaltyList penalties;
    Student(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.requests = new StudentRequestList();
        this.penalties = new PenaltyList();
    }
    void displayProfile(){
        System.out.println("\n===== STUDENT PROFILE =====");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Total Penalty Amount: Rs. " + penalties.getTotalPenalty());
    }
}

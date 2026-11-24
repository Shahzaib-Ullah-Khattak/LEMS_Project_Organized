class PenaltyNode {
    double amount;
    String reason;
    PenaltyNode next;
    PenaltyNode(double amount, String reason) {
        this.amount = amount;
        this.reason = reason;
        this.next = null;
    }
}

class RequestNode {
    BorrowRequest data;
    RequestNode next;
    RequestNode(BorrowRequest data) {
        this.data = data;
        this.next = null;
    }
}

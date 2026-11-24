class HeapNode {
    BorrowRequest data;
    HeapNode left;
    HeapNode right;
    HeapNode parent;
    HeapNode(BorrowRequest data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.parent = null;
    }
}

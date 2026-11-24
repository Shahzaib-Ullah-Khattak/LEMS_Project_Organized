class EquipmentNode {
    Equipment data;
    EquipmentNode left;
    EquipmentNode right;
    int height;
    EquipmentNode(Equipment data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 1;
    }
}

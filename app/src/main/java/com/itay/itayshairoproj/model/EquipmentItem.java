package com.itay.itayshairoproj.model;

public class EquipmentItem {
    private String itemId;
    private String name;
    private String category;
    private int availableQuantity;

    // בנאי ריק
    public EquipmentItem() {}

    public EquipmentItem(String itemId, String name, String category, int availableQuantity) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.availableQuantity = availableQuantity;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(int availableQuantity) { this.availableQuantity = availableQuantity; }

    @Override
    public String toString() {
        return "EquipmentItem{" +
                "itemId='" + itemId + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", availableQuantity=" + availableQuantity +
                '}';
    }
}

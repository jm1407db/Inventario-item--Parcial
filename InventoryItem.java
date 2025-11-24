public class InventoryItem {
private String name;
private int quantity;
private double unitPrice;
public InventoryItem(String name, int quantity, double unitPrice) {
    if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
    if (unitPrice < 0) throw new IllegalArgumentException("Price cannot be negative");
    this.name = name;
    this.quantity = quantity;
    this.unitPrice = unitPrice;
}
public void restock(int amount) {
    if (amount <= 0) throw new IllegalArgumentException("Restock amount must be positive");
    quantity += amount;
}
public void sell(int amount) {
    if (amount <= 0) throw new IllegalArgumentException("Sell amount must be positive");
    if (amount > quantity) throw new IllegalArgumentException("Insufficient inventory");
    quantity -= amount;
}
public String getName() {
    return name;
}
public double getUnitPrice() {
    return unitPrice;
}
public double getTotalValue() {
    return quantity * unitPrice;
}
public int getQuantity() {
    return quantity;
}
}


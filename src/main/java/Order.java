
public class Order {
    public static final String OPEN = "OPEN";
    public static final String PAID = "PAID";

    private int id;
    private final int tableNumber;
    private final String dishName;
    private final int quantity;
    private final int price;
    private final String status;

    public Order(int id, int tableNumber, String dishName, int quantity, int price, String status) {
        this.id = id;
        this.tableNumber = tableNumber;
        this.dishName = dishName;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }

    public Order(int tableNumber, String dishName, int quantity, int price, String status) {
        this(0, tableNumber, dishName, quantity, price, status);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTableNumber() { return tableNumber; }
    public String getDishName() { return dishName; }
    public int getQuantity() { return quantity; }
    public int getPrice() { return price; }
    public String getStatus() { return status; }

    public int getTotal() { return quantity * price; }
}

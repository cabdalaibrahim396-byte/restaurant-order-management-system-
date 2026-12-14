package Assignment;

public class RestaurantOrder {

    int orderId;
    String customerName;
    String foodName;
    int quantity;
    double price;

    RestaurantOrder(int id, String name, String food,int qty, double amount)
    {


        orderId = id;
        customerName = name;
        foodName = food;
        quantity = qty;
        price = amount;
    }

    public void displayOrder() {

        System.out.println("Order ID " + orderId);
        System.out.println("Customer Name " + customerName);
        System.out.println("Food Name " + foodName);
        System.out.println("Quantity " + quantity);
        System.out.println("Price"  + price);

    }
}
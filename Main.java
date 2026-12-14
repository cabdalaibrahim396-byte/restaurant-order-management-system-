package Assignment;



public class Main {

    public static void main(String[] args) {

        RestaurantOrder[] orders = {

                new RestaurantOrder(101, "Abdullahi ibrahim mohamed ", "finger fish ", 2, 50),
                new RestaurantOrder(102, "Ayisha abdi omer ", "Pasta", 1, 20),
                new RestaurantOrder(103, "jama husien qasim", "Rice", 3, 60),
                new RestaurantOrder(104, "said abdirisaq salad ", "Chicken", 2, 40),
                new RestaurantOrder(105, "Ali Amin elmi ", "chips", 2, 10.5),
                new RestaurantOrder(106, "sabrin cabsiye mohamed ", "cambulo ", 3, 15.5)
        };

        LinkedQueue<RestaurantOrder> orderQueue =
                new LinkedQueue<>();

        /// Add all orders
        for (int i = 0; i < orders.length; i++) {
            orderQueue.Add(orders[i]);
        }

        /// Display all orders
        System.out.println("all order ");
        orderQueue.displayAll();

        /// Display first order
        System.out.println("first order");
        orderQueue.First().displayOrder();

        //// Display last order
        System.out.println("last order ");
        orderQueue.Last().displayOrder();

        //// Search order
        System.out.println("search order ");
        orderQueue.Search(102);

        /// count pending orders
        System.out.println("pending order  " + orderQueue.Size());

        /// Process first order
        System.out.println("fist order");
        orderQueue.dequeue().displayOrder();


        /// Display remaining orders
        System.out.println("remaining orders ");
        orderQueue.displayAll();

        ///
        ///Count remaining orders
        System.out.println("remaining " + orderQueue.Size());

        /// Clear all orders
        System.out.println("CLEAR ALL ORDERS");
        orderQueue.Clear();

        /// Display pending orders
        System.out.println("pending orders " + orderQueue.Size());
    }
}

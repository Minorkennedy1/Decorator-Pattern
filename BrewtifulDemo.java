public class BrewtifulDemo {
    public static void main(String[] args) {
        Coffee order = new BlackCoffee();        // ₱100
        order = new Milk(order);                 // +₱25
        order = new CaramelSyrup(order);         // +₱40

        System.out.println("Order: " + order.getDescription());
        System.out.println("Total Cost: ₱" + order.getCost());
    }
}

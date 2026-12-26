public class FoodOrder extends CafeService {
    private String foodItem;
    private double price;

    public FoodOrder(String id, String name, String foodItem, double price) {
        super(id, name, ServiceType.FOOD);
        this.foodItem = foodItem;
        this.price = price;
    }

    @Override
    public double calculateCost() {
        return price;
    }

    @Override
    public String getSummary() {
        return "Food: " + foodItem;
    }
}
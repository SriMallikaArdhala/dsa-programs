package exceptionhandleDemo;
import static java.lang.System.out;

class DeliverySeriveNotAvailable extends Exception {
    public DeliverySeriveNotAvailable(String msg) {
        super(msg);
    }
}

class Restaurant {

    private String restaurantName;
    private int deliveryRadius;

    Restaurant( String restaurantName, int deliveryRadius) {
       super();
        this.restaurantName = restaurantName;
        this.deliveryRadius = deliveryRadius;
    }

    public String getRestaurantName() {
        return restaurantName;
    }
    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }
    public int getDeliveryRadius() {
        return deliveryRadius;
    }
    public void setDistance(int distance) {
        this.deliveryRadius = distance;
    }
}

class DeliveryService {

    public void placeOrder(Restaurant rt,int customerDistance) throws DeliverySeriveNotAvailable {
        out.println("Restaurant name: "+rt.getRestaurantName()) ;
        out.println("Customer ratius: "+customerDistance);
        out.println("Maximum delivery radius: "+rt.getDeliveryRadius());
        if(customerDistance >rt.getDeliveryRadius()){
            throw new DeliverySeriveNotAvailable("No service available");
        }else{
            out.println("Delievry service available");

        }
    }

    }

public class FoodApp {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Restaurant 1",5);
        DeliveryService service = new DeliveryService();
        try{
            service.placeOrder(restaurant,7);
        }catch(DeliverySeriveNotAvailable e){
            out.println(e.getMessage());
        }finally{
            out.println("thank u for visiting");
        }
        out.println("Application closes");
    }
}

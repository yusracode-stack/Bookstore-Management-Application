package model;

/**
 *
 * @author yusra
 */
public class Customer extends User {
    
    // Adding instance varaibles
    private int points;
    private CustomerState state;
    
    // Adding the constructor
    public Customer(String username, String password, int points) {
        super(username, password);
        // Intializing the instance varaibles
        this.points = points;
        updateState();
    }
    // Adding the getter methods 
    public int getPoints() {
        return points;
    }
    public CustomerState getState() {
            return state;
    }
    public void setState(CustomerState state) { // Adding the setter method
        this.state = state;
}
    public void addPoints(double amountSpent) { // Adding points based on the amount spent
        // Manuel: Every 1 CAD spent by the customer, they earn 10 points
        int earned = (int)(amountSpent * 10);
        points = points + earned;
        updateState();
    }
    // Updating the customer's state based on their current points
    public void updateState() {
        if (points >= 1000) {
            state = new GoldState();
        } else {
            state = new SilverState();
        }
    }
    public double buy(double totalCost) { // When you don't redeem points
        addPoints(totalCost);
        return totalCost;
    }
    public double redeemPoints(double totalCost) { // When you do redeem points
        // Manuel: Every 100 points redeemed, only 1 CAD is deducted from transaction cost
        double discount = points / 100.00;
        double finalCost = totalCost - discount;
        
        if (finalCost < 0) {
            finalCost = 0;
        }
        int pointsUsed = (int)(discount * 100); // Finding how many points were currently used
        points = points - pointsUsed;
        
        addPoints(finalCost); // Once redeemed, earning points on the final cost
        
        updateState();
        return finalCost;
    }
        
}

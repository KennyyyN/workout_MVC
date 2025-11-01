package net.kenster;

public class WellnessDemo {
    public static void main(String[] args) {
        wellness model = retrieveWorkoutFromDatabase();
        wellnessView view = new wellnessView();
        wellnessController controller = new wellnessController(model, view);

        controller.updateNutrientView();
        controller.updateWorkoutView();
        controller.setRepNum(20);
        controller.updateWorkoutView();
    }

    private static wellness retrieveWorkoutFromDatabase() {
        // Simulate retrieving data from a database
        wellness workout = new wellness();
        workout.setWorkoutName("Push Ups");
        workout.setSetsNum(4);
        workout.setRepNum(15);
        workout.setFoodName("Chicken Breast");
        workout.setCalories(300);
        workout.setProtein(40);
        return workout;
    }
    
}

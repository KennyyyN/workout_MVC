package net.kenster;

public class wellnessController {
    private wellness model; // Model object
    private wellnessView view; // View object

    public wellnessController(wellness model, wellnessView view) {
        this.model = model;
        this.view = view;
    }

    public void setWorkoutName(String workoutName) {
        model.setWorkoutName(workoutName);
    }

    public String getWorkoutName() {
        return model.getWorkoutName();
    }

    public void setSetsNum(int setsNum) {
        model.setSetsNum(setsNum);
    }

    public int getSetsNum() {
        return model.getSetsNum();
    }

    public void setRepNum(int repNum) {
        model.setRepNum(repNum);
    }

    public int getRepNum() {
        return model.getRepNum();
    }

    public void setFoodName(String foodName) {
        model.setFoodName(foodName);
    }

    public String getFoodName() {
        return model.getFoodName();
    }

    public void setCalories(int calories) {
        model.setCalories(calories);
    }

    public int getCalories() {
        return model.getCalories();
    }

    public void setProtein(int protein) {
        model.setProtein(protein);
    }

    public int getProtein() {
        return model.getProtein();
    }

    // Update the view with workout and nutrients details, controller view object

    public void updateWorkoutView() {
        view.printWorkoutDetails(model.getWorkoutName(), model.getSetsNum(), model.getRepNum());
    }

    public void updateNutrientView() {
        view.printNutrientDetails(model.getFoodName(), model.getCalories(), model.getProtein());
    }
}

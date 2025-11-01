package net.kenster;

public class wellnessView {

    public void printWorkoutDetails(String workoutName, int setsNum, int repNum) {
        System.out.print("Workout: " + workoutName + ", ");
        System.out.print("Sets: " + setsNum + ", ");
        System.out.println("Reps: " + repNum);
    }

    public void printNutrientDetails(String foodName, int calories, int protein) {
        System.out.print("Meal: " + foodName + ", ");
        System.out.print("Calories: " + calories + ", ");
        System.out.println("Protein: " + protein + "g");
    }
    
}

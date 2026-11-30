package CS193Project;
import java.io.IOException;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.BufferedWriter;

public class main {
    public static void main(String[] args) {
        PurdueDining dining = new PurdueDining();

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        //Variables
        String preferredDiningHall = null;
        int height = 0;
        int weight = 0;
        int metabolismRate = 0;
        int remainingCalories = 0;
        int age = 1;
        boolean isMale = false; // true for male, false for female
        String lifeStyle = "sedentary";
        String date = null;

        //Macros
        double total_protein = 0;
        double total_fat = 0;
        double total_carb = 0;
        double total_fiber = 0;
        double total_sugar = 0;
        double total_calories = 0;

        //Conditions
        boolean proteinCondition = false;
        boolean fatCondition = false;
        boolean carbCondition = false;
        boolean fiberCondition = false;
        boolean sugarCondition = false;

        //Ratios
        double proteinRatio = .8;
        double fatRatio = .75;
        double carbRatio = 4;
        double fiberAmount = 25;
        double sugarAmount = 0;


        System.out.println("Entering your preferred dining hall will recommend things available there.");
        try {
            System.out.print("Enter your preferred dining hall: ");
            preferredDiningHall = reader.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.print("Enter the date (MM-DD-YYYY): ");
            date = reader.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.print("Enter your height (in centimeters): ");
            height = Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid height format.");
        }

        try {
            System.out.print("Enter your weight (in kilograms): ");
            weight = Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid weight format.");
        }

        try {
            System.out.print("Enter your age: ");
            age = Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format.");
        }

        try {
            System.out.print("Are you male? (true/false): ");
            isMale = Boolean.parseBoolean(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid gender format.");
        }
        try {
            System.out.print("Enter your lifestyle (sedentary, active, very active): ");
            lifeStyle = reader.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        if(isMale) {
            metabolismRate = (int) (10.0 * weight + (6.25 * height) - (5 * age) + 5);
            sugarAmount = 36;
        } else {
            metabolismRate = (int) (10.0 * weight + (6.25 * height) - (5 * age) - 161);
            sugarAmount = 25;
        }
        switch(lifeStyle) {
            case "sedentary":
                metabolismRate = (int) (metabolismRate * 1.2);
                break;
            case "active":
                metabolismRate = (int) (metabolismRate * 1.55);
                break;
            case "very active":
                metabolismRate = (int) (metabolismRate * 1.9);
                break;
            default:
                System.out.println("Invalid lifestyle.");
        }
        System.out.println("Your estimated daily calorie needs (including activity) are: " + metabolismRate + " calories.");

    }

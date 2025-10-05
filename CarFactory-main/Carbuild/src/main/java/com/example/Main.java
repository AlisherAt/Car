package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🔧 Demonstrating Abstract Factory + Bridge Pattern");
        System.out.print("Choose car family (luxury/economy): ");
        String familyChoice = scanner.nextLine().trim().toLowerCase();

        // Abstract Factory for components
        CarComponentsFactory componentsFactory;
        CarImplementation carImpl;
        if (familyChoice.equals("luxury")) {
            componentsFactory = new LuxuryCarComponentsFactory();
            carImpl = new LuxuryCarImplementation();
        } else {
            componentsFactory = new EconomyCarComponentsFactory();
            carImpl = new EconomyCarImplementation();
        }

        // === 1. Use Abstract Factory + Builder to create DATA objects ===
        CarFactory sportsDataFactory = new SportsCarFactory((CarImplementation) componentsFactory);
        CarFactory familyDataFactory = new FamilyCarFactory((CarImplementation) componentsFactory);

        CarAbstraction supercarData = sportsDataFactory.createCar("Ferrari SF90", "Rosso Corsa");
        CarAbstraction minivanData = familyDataFactory.createCar("Toyota Sienna", "Pearl White");

        System.out.println("\n📊 Data-Only Cars (via Builder):");
        System.out.println("🏎️  " + supercarData);
        System.out.println("🚐  " + minivanData);

        // === 2. Use Bridge to create BEHAVIORAL objects ===
        CarAbstraction supercarBridge = new SportsCarBridge(carImpl, "Ferrari SF90", "Rosso Corsa");
        CarAbstraction minivanBridge = new FamilyCarBridge(carImpl, "Toyota Sienna", "Pearl White") {
            @Override
            public void startJourney(String destination) {

            }

            @Override
            public String getModel() {
                return "";
            }

            @Override
            public String getColor() {
                return "";
            }

            @Override
            public int getSeats() {
                return 0;
            }
        };

        System.out.println("\n🚀 Behavioral Cars (via Bridge):");
        supercarBridge.startJourney("Monaco Grand Prix");
        minivanBridge.startJourney("National Park");

        // === 3. Custom Car via Builder (unchanged) ===
        System.out.println("\n🛠️  Custom Car Builder");
        try {
            Car customCar = buildCarFromUserInput(scanner, componentsFactory);
            System.out.println("\n✅ Your Custom Car:");
            System.out.println(customCar);
        } catch (IllegalArgumentException e) {
            System.err.println("❌ Error: " + e.getMessage());
        }

        scanner.close();
    }

    // --- Keep your existing helper methods unchanged ---
    private static Car buildCarFromUserInput(Scanner scanner, CarComponentsFactory factory) {
        System.out.print("Enter car model: ");
        String model = scanner.nextLine().trim();
        if (model.isEmpty()) throw new IllegalArgumentException("Model cannot be empty.");

        int seats = parseInt(scanner, "Enter number of seats: ");

        System.out.print("Enter engine type: ");
        String engineType = scanner.nextLine().trim();
        double hp = parseDouble(scanner, "Enter horsepower: ");

        Engine engine = new Engine(engineType, hp);

        System.out.print("Color: ");
        String color = scanner.nextLine().trim();

        System.out.print("GPS? (true/false): ");
        boolean gps = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("Trip Computer? (true/false): ");
        boolean tripComp = Boolean.parseBoolean(scanner.nextLine().trim());

        return new Car.Builder(model)
                .seats(seats)
                .engine(engine)
                .color(color)
                .gps(gps)
                .tripComputer(tripComp)
                .build();
    }

    private static int parseInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number.");
        }
    }

    private static double parseDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number.");
        }
    }
}
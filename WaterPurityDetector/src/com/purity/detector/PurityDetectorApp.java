package com.purity.detector;

import java.util.List;
import java.util.Random;

// 6. MAIN CLASS (Program Execution)
public class PurityDetectorApp {

    // Simulates reading sensor data from a device, including potential failure
    public static SensorData readDataFromDevice() throws SensorReadException {
        Random random = new Random();
        System.out.println("\n🔗 Attempting to read data from physical device...");
        
        // Simulate a 10% chance of a device connection failure (Exception)
        if (random.nextInt(10) == 0) {
            throw new SensorReadException("Device timed out or communication error occurred.");
        }
        
        // Simulate valid readings (random values to show varying results)
        double simulatedpH = 5.0 + (10.0 - 5.0) * random.nextDouble();
        int simulatedTDS = 100 + random.nextInt(1000); 
        double simulatedTurbidity = random.nextDouble() * 3.0; 
        // Simulates a low chance of contamination being TRUE
        boolean simulatedEColi = random.nextBoolean() && random.nextBoolean() && random.nextBoolean();

        System.out.println("✅ Data acquisition successful.");
        // Static method returns a new object instance
        return new SensorData(simulatedpH, simulatedTDS, simulatedTurbidity, simulatedEColi); 
    }

    public static void main(String[] args) {
        System.out.println("💧 --- Advanced Water Purity Detector --- 💧");
        
        SensorData readings = null;
        
        // Try-Catch Block (Exception Handling)
        try {
            readings = readDataFromDevice(); 
        } catch (SensorReadException e) {
            System.err.println("\n🛑 CRITICAL ERROR: " + e.getMessage());
            // Program termination upon critical failure
            return; 
        } finally {
             // The finally block executes every time
            System.out.println("--- Reading process concluded. ---"); 
        }

        // The logic proceeds only if data acquisition was successful
        if (readings == null) return; 

        System.out.println("\n--- Sensor Readings ---");
        System.out.println(readings.toString()); // Calling the overridden toString() method

        PurityCheckFactory factory = new PurityCheckFactory();
        List<PurityChecker> checkers = factory.getAllCheckers();
        boolean isPotable = true;

        System.out.println("\n--- Detailed Parameter Analysis ---");
        
        // Enhanced For Loop (Collection Iteration)
        for (PurityChecker checker : checkers) { 
            // Polymorphism: the correct 'check' method is called at runtime
            String result = checker.check(readings); 
            System.out.println(checker.getParameterName() + ": " + result);

            // Simple check to determine final status
            if (result.startsWith("❌") || result.startsWith("🔴")) {
                isPotable = false;
            }
        }

        // Conditional (Ternary) Operator
        String finalStatus = isPotable ? "✅ POTABLE (Safe to Drink)" : "❌ NOT POTABLE (Contaminated)";
        
        System.out.println("\n=============================================");
        System.out.println("FINAL WATER POTABILITY STATUS: " + finalStatus);
        System.out.println("=============================================");
    }
}                                    
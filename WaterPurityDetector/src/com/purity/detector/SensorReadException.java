package com.purity.detector;

// 5. EXCEPTION HANDLING (Custom Exception)
class SensorReadException extends Exception {
    public SensorReadException(String message) {
        // Calling the parent class (Exception) constructor
        super(message); 
    }
}
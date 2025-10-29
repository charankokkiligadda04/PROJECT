
    package com.purity.detector;

 // 1. INTERFACE (Abstraction & Contract)
 public interface PurityChecker {
     // Abstract method to be implemented by concrete checker classes
     String check(SensorData data);
     
     // Default method (Java 8+) for common information
     default String getParameterName() {
         return "Unknown Parameter";
     }
 }
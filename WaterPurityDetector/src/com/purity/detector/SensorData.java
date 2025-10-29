package com.purity.detector;

// 2. ENCAPSULATION (Data Class)
class SensorData {
    private final double pH;
    private final int tds; // Total Dissolved Solids (mg/L or ppm)
    private final double turbidity; // Nephelometric Turbidity Units (NTU)
    private final boolean hasEColi;
    
    // Constructor (Initialization)
    public SensorData(double pH, int tds, double turbidity, boolean hasEColi) {
        this.pH = pH;
        this.tds = tds;
        this.turbidity = turbidity;
        this.hasEColi = hasEColi;
    }

    // Getters (Encapsulation/Access Control)
    public double getpH() { return pH; }
    public int getTds() { return tds; }
    public double getTurbidity() { return turbidity; }
    public boolean hasEColi() { return hasEColi; }

    @Override // Override (Polymorphism)
    public String toString() {
        return String.format(
            "   - pH: %.2f\n   - TDS: %d ppm\n   - Turbidity: %.2f NTU\n   - E. Coli: %b",
            pH, tds, turbidity, hasEColi
        );
    }
}
package com.purity.detector;

class pHChecker implements PurityChecker {
    private static final double MIN_PH = 6.5;
    private static final double MAX_PH = 8.5;

    @Override
    public String getParameterName() { return "pH Level"; }

    @Override
    public String check(SensorData data) {
        if (data.getpH() < MIN_PH || data.getpH() > MAX_PH) {
            return "❌ pH Alert: Out of range (" + String.format("%.2f", data.getpH()) + ").";
        }
        return "✅ pH is acceptable.";
    }
}
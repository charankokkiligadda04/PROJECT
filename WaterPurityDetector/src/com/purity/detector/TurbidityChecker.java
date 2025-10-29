package com.purity.detector;

class TurbidityChecker implements PurityChecker {
    private static final double MAX_TURBIDITY_NTU = 1.0;

    @Override
    public String getParameterName() { return "Turbidity (NTU)"; }

    @Override
    public String check(SensorData data) {
        if (data.getTurbidity() > MAX_TURBIDITY_NTU) {
            return "❌ Turbidity Alert: " + String.format("%.2f", data.getTurbidity()) + " NTU exceeds " + MAX_TURBIDITY_NTU + " NTU limit.";
        }
        return "✅ Turbidity is acceptable.";
    }
}
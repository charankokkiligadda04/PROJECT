package com.purity.detector;

class EColiChecker implements PurityChecker {
    @Override
    public String getParameterName() { return "Biological Contamination (E. Coli)"; }

    @Override
    public String check(SensorData data) {
        if (data.hasEColi()) {
            return "🔴 BIOLOGICAL DANGER: E. Coli detected! UNSAFE.";
        }
        return "✅ Biological check passed.";
    }
}
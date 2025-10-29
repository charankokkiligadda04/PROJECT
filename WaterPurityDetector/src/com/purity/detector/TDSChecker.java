package com.purity.detector;

class TDSChecker implements PurityChecker {
    private static final int MAX_TDS_PPM = 500;

    @Override
    public String getParameterName() { return "Total Dissolved Solids (TDS)"; }

    @Override
    public String check(SensorData data) {
        if (data.getTds() > MAX_TDS_PPM) {
            return "❌ TDS Alert: " + data.getTds() + " ppm exceeds " + MAX_TDS_PPM + " ppm limit.";
        }
        return "✅ TDS is acceptable.";
    }
}
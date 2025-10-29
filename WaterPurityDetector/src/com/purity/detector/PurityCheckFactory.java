package com.purity.detector;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

// 3. COLLECTIONS (Factory Pattern)
class PurityCheckFactory {
    // Map to hold checkers for easy retrieval (Collection/Generics)
    private final Map<String, PurityChecker> checkers; 

    public PurityCheckFactory() {
        this.checkers = new HashMap<>();
        // Add instances of concrete checker classes
        checkers.put("pH", new pHChecker());
        checkers.put("TDS", new TDSChecker());
        checkers.put("Turbidity", new TurbidityChecker());
        checkers.put("EColi", new EColiChecker());
    }

    public List<PurityChecker> getAllCheckers() {
        // Returns a List for ordered processing (Collection)
        return new ArrayList<>(checkers.values()); 
    }
}
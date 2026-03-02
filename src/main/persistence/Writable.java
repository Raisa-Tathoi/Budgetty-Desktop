package persistence;

// All persistence code is modelled after the Sample Application provided in Phase 2 instructions

import org.json.JSONObject;

public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();  
}

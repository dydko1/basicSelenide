package com.dydko.context;


import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private final Map<String, Object> data =
            new HashMap<>();

    public void addElement(String key, Object value) {
        data.put(key, value);
    }

    public <T> T get(String key) {
        return (T) data.get(key);
    }
}

package Projects;

import java.util.*;

public class Analytics {
    private String title;
    private Map<String, String> metrics;
    
    public Analytics(String title) {
        this.title = title;
        this.metrics = new LinkedHashMap<>();
    }
    
    public void addMetric(String key, String value) {
        metrics.put(key, value);
    }
    
    public void addMetrics(Map<String, String> additionalMetrics) {
        metrics.putAll(additionalMetrics);
    }
    
    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Map<String, String> getMetrics() { return metrics; }
    
    public void display() {
        System.out.println("\n" + title + ":");
        for (Map.Entry<String, String> metric : metrics.entrySet()) {
            System.out.println("  " + metric.getKey() + ": " + metric.getValue());
        }
    }
    
    @Override
    public String toString() {
        return String.format("Analytics{title='%s', metrics=%d}", title, metrics.size());
    }
} 
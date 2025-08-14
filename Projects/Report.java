package Projects;

import java.time.LocalDateTime;
import java.util.*;

public class Report {
    private String id;
    private String title;
    private String description;
    private LocalDateTime generatedAt;
    private Map<String, String> data;
    
    public Report(String title, String description) {
        this.id = generateReportId();
        this.title = title;
        this.description = description;
        this.generatedAt = LocalDateTime.now();
        this.data = new LinkedHashMap<>();
    }
    
    private String generateReportId() {
        return "REPORT_" + System.currentTimeMillis();
    }
    
    public void addData(String key, String value) {
        data.put(key, value);
    }
    
    public void addData(Map<String, String> additionalData) {
        data.putAll(additionalData);
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public Map<String, String> getData() { return data; }
    
    public void display() {
        System.out.println("\n=== " + title.toUpperCase() + " ===");
        System.out.println("Generated: " + generatedAt);
        System.out.println("Description: " + description);
        System.out.println("---");
        
        for (Map.Entry<String, String> entry : data.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("---");
    }
    
    @Override
    public String toString() {
        return String.format("Report{id='%s', title='%s', dataPoints=%d}", 
                           id, title, data.size());
    }
} 
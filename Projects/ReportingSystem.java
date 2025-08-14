package Projects;

import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class ReportingSystem {
    private List<Report> reports;
    private Map<String, Analytics> analytics;
    
    public ReportingSystem() {
        this.reports = new ArrayList<>();
        this.analytics = new HashMap<>();
    }
    
    public void generateWasteGenerationReport(List<Bin> bins, String area, LocalDate startDate, LocalDate endDate) {
        Report report = new Report("Waste Generation Report", "Waste generation patterns by area and time");
        
        Map<WasteType, Double> wasteByType = new HashMap<>();
        double totalWaste = 0.0;
        
        for (Bin bin : bins) {
            if (bin.getLocation().contains(area)) {
                wasteByType.merge(bin.getWasteType(), bin.getCurrentLevel(), Double::sum);
                totalWaste += bin.getCurrentLevel();
            }
        }
        
        report.addData("Total Waste Generated", String.format("%.2f kg", totalWaste));
        report.addData("Report Period", startDate + " to " + endDate);
        report.addData("Area", area);
        
        for (Map.Entry<WasteType, Double> entry : wasteByType.entrySet()) {
            report.addData(entry.getKey().getDisplayName(), 
                         String.format("%.2f kg (%.1f%%)", entry.getValue(), 
                                     (entry.getValue() / totalWaste) * 100));
        }
        
        reports.add(report);
        System.out.println("Waste generation report generated successfully!");
    }
    
    public void generateCollectionEfficiencyReport(List<CollectionSchedule> schedules) {
        Report report = new Report("Collection Efficiency Report", "Collection efficiency metrics");
        
        int totalCollections = schedules.size();
        int completedCollections = 0;
        double totalDuration = 0.0;
        double totalDistance = 0.0;
        
        for (CollectionSchedule schedule : schedules) {
            if ("Completed".equals(schedule.getStatus())) {
                completedCollections++;
                totalDuration += schedule.getDuration();
                totalDistance += schedule.getRoute().getTotalDistance();
            }
        }
        
        double completionRate = (double) completedCollections / totalCollections * 100;
        double avgDuration = completedCollections > 0 ? totalDuration / completedCollections : 0;
        double avgDistance = completedCollections > 0 ? totalDistance / completedCollections : 0;
        
        report.addData("Total Collections", String.valueOf(totalCollections));
        report.addData("Completed Collections", String.valueOf(completedCollections));
        report.addData("Completion Rate", String.format("%.1f%%", completionRate));
        report.addData("Average Duration", String.format("%.1f minutes", avgDuration));
        report.addData("Average Distance", String.format("%.1f km", avgDistance));
        
        reports.add(report);
        System.out.println("Collection efficiency report generated successfully!");
    }
    
    public void generateRecyclingReport(List<Bin> bins) {
        Report report = new Report("Recycling Report", "Recycling rates by waste type");
        
        Map<WasteType, Double> recyclingData = new HashMap<>();
        double totalRecyclable = 0.0;
        
        for (Bin bin : bins) {
            if (bin.getWasteType() == WasteType.RECYCLABLE) {
                recyclingData.merge(WasteType.RECYCLABLE, bin.getCurrentLevel(), Double::sum);
                totalRecyclable += bin.getCurrentLevel();
            }
        }
        
        double totalWaste = bins.stream().mapToDouble(Bin::getCurrentLevel).sum();
        double recyclingRate = totalWaste > 0 ? (totalRecyclable / totalWaste) * 100 : 0;
        
        report.addData("Total Recyclable Waste", String.format("%.2f kg", totalRecyclable));
        report.addData("Overall Recycling Rate", String.format("%.1f%%", recyclingRate));
        report.addData("Total Waste", String.format("%.2f kg", totalWaste));
        
        reports.add(report);
        System.out.println("Recycling report generated successfully!");
    }
    
    public void generateCostAnalysisReport(List<CollectionSchedule> schedules) {
        Report report = new Report("Cost Analysis Report", "Operational costs and savings analysis");
        
        double totalFuelCost = 0.0;
        double totalLaborCost = 0.0;
        double totalMaintenanceCost = 0.0;
        double totalSavings = 0.0;
        
        for (CollectionSchedule schedule : schedules) {
            if ("Completed".equals(schedule.getStatus())) {
                // Calculate costs based on route metrics
                double distance = schedule.getRoute().getTotalDistance();
                double duration = schedule.getDuration();
                
                // Fuel cost: $0.15 per km
                totalFuelCost += distance * 0.15;
                
                // Labor cost: $25 per hour
                totalLaborCost += (duration / 60) * 25;
                
                // Maintenance cost: $5 per collection
                totalMaintenanceCost += 5.0;
                
                // Savings from recycling: $0.10 per kg of recyclable waste
                double recyclableWaste = schedule.getRoute().getBins().stream()
                    .filter(bin -> bin.getWasteType() == WasteType.RECYCLABLE)
                    .mapToDouble(Bin::getCurrentLevel)
                    .sum();
                totalSavings += recyclableWaste * 0.10;
            }
        }
        
        double totalCost = totalFuelCost + totalLaborCost + totalMaintenanceCost;
        double netCost = totalCost - totalSavings;
        
        report.addData("Total Fuel Cost", String.format("$%.2f", totalFuelCost));
        report.addData("Total Labor Cost", String.format("$%.2f", totalLaborCost));
        report.addData("Total Maintenance Cost", String.format("$%.2f", totalMaintenanceCost));
        report.addData("Total Operational Cost", String.format("$%.2f", totalCost));
        report.addData("Total Savings from Recycling", String.format("$%.2f", totalSavings));
        report.addData("Net Cost", String.format("$%.2f", netCost));
        
        reports.add(report);
        System.out.println("Cost analysis report generated successfully!");
    }
    
    public void displayReports(User user) {
        System.out.println("\n=== REPORTS ===");
        if (reports.isEmpty()) {
            System.out.println("No reports available.");
            return;
        }
        
        for (int i = 0; i < reports.size(); i++) {
            Report report = reports.get(i);
            System.out.println((i + 1) + ". " + report.getTitle());
        }
        
        System.out.print("Select report to view (or 0 to go back): ");
        // In a real implementation, you would handle user input here
    }
    
    public void showAnalytics() {
        System.out.println("\n=== SYSTEM ANALYTICS ===");
        
        // Generate sample analytics
        Analytics wasteAnalytics = new Analytics("Waste Generation Patterns");
        wasteAnalytics.addMetric("Total Bins", "25");
        wasteAnalytics.addMetric("Active Bins", "23");
        wasteAnalytics.addMetric("Overflowing Bins", "2");
        wasteAnalytics.addMetric("Average Fill Level", "65%");
        
        Analytics collectionAnalytics = new Analytics("Collection Performance");
        collectionAnalytics.addMetric("Collections Today", "8");
        collectionAnalytics.addMetric("Collections This Week", "45");
        collectionAnalytics.addMetric("Average Collection Time", "45 minutes");
        collectionAnalytics.addMetric("On-Time Rate", "92%");
        
        Analytics userAnalytics = new Analytics("User Engagement");
        userAnalytics.addMetric("Active Users", "156");
        userAnalytics.addMetric("Issues Reported Today", "3");
        userAnalytics.addMetric("Average Response Time", "2.5 hours");
        userAnalytics.addMetric("User Satisfaction", "4.2/5");
        
        analytics.put("Waste", wasteAnalytics);
        analytics.put("Collection", collectionAnalytics);
        analytics.put("Users", userAnalytics);
        
        for (Analytics analytics : this.analytics.values()) {
            System.out.println("\n" + analytics.getTitle() + ":");
            for (Map.Entry<String, String> metric : analytics.getMetrics().entrySet()) {
                System.out.println("  " + metric.getKey() + ": " + metric.getValue());
            }
        }
    }
    
    public void generateMonthlyReport() {
        System.out.println("\n=== GENERATING MONTHLY REPORT ===");
        
        // Generate all types of reports
        generateWasteGenerationReport(new ArrayList<>(), "All Areas", 
                                    LocalDate.now().minusMonths(1), LocalDate.now());
        generateCollectionEfficiencyReport(new ArrayList<>());
        generateRecyclingReport(new ArrayList<>());
        generateCostAnalysisReport(new ArrayList<>());
        
        System.out.println("Monthly report generation completed!");
    }
} 
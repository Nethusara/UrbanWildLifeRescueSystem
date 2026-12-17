package model;

import java.time.LocalDate;

public class RescueReport {

    private String reportId;
    private LocalDate generatedDate;
    private int completedCount;
    private int pendingCount;
    private String reportContent;

    public RescueReport(String reportId, int completedCount,
                        int pendingCount, String reportContent) {

        this.reportId = reportId;
        this.generatedDate = LocalDate.now();
        this.completedCount = completedCount;
        this.pendingCount = pendingCount;
        this.reportContent = reportContent;
    }

    public String getReportId() {
        return reportId;
    }

    public LocalDate getGeneratedDate() {
        return generatedDate;
    }

    public int getCompletedCount() {
        return completedCount;
    }

    public int getPendingCount() {
        return pendingCount;
    }

    public String getReportContent() {
        return reportContent;
    }
}
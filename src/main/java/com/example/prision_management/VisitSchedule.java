package com.example.prision_management;

import java.time.LocalDate;
import java.time.LocalTime;

public class VisitSchedule {

    private String scheduleId;
    private String requestId;
    private LocalDate visitDate;
    private LocalTime visitTime;
    private String status;

    public VisitSchedule(String scheduleId, String requestId, LocalDate visitDate, LocalTime visitTime) {
        this.scheduleId = scheduleId;
        this.requestId = requestId;
        this.visitDate = visitDate;
        this.visitTime = visitTime;
        this.status = "PENDING";
    }

    public String getScheduleId() {
        return scheduleId;
    }


    public void setScheduleId(String scheduleId) {

        this.scheduleId = scheduleId;
    }

    public String getRequestId() {

        return requestId;
    }

    public void setRequestId(String requestId) {

        this.requestId = requestId;
    }

    public LocalDate getVisitDate() {

        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {

        this.visitDate = visitDate;
    }

    public LocalTime getVisitTime() {

        return visitTime;
    }

    public void setVisitTime(LocalTime visitTime) {

        this.visitTime = visitTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }

    public boolean schedule() {
        if (requestId == null || requestId.isBlank()) {
            return false;
        }
        if (visitDate == null || visitDate.isBefore(LocalDate.now())) {
            return false;
        }
        if (visitTime == null) {
            return false;
        }
        status = "SCHEDULED";
        return true;
    }

    public void cancel() {
        status = "CANCELLED";

    }

    public String getDetails() {
        return "Schedule " + scheduleId + " | Request " + requestId
                + " | " + visitDate + " at " + visitTime + " | " + status;
    }

    @Override
    public String toString() {
        return "VisitSchedule{" +
                "scheduleId='" + scheduleId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", visitDate=" + visitDate +
                ", visitTime=" + visitTime +
                ", status='" + status + '\'' +
                '}';
    }
}

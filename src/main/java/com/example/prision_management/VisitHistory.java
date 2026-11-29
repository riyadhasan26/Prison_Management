package com.example.prision_management;

public class VisitHistory {

    private String prisonerId;
    private String visitDate;
    private String visitTime;

    public VisitHistory(String prisonerId, String visitDate, String visitTime) {
        this.prisonerId = prisonerId;
        this.visitDate = visitDate;
        this.visitTime = visitTime;
    }

    public String getPrisonerId() {
        return prisonerId;
    }

    public void setPrisonerId(String prisonerId) {
        this.prisonerId = prisonerId;
    }

    public String getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(String visitDate) {
        this.visitDate = visitDate;
    }

    public String getVisitTime() {
        return visitTime;
    }

    public void setVisitTime(String visitTime) {
        this.visitTime = visitTime;
    }

    @Override
    public String toString() {
        return "VisitHistory{" +
                "prisonerId='" + prisonerId + '\'' +
                ", visitDate='" + visitDate + '\'' +
                ", visitTime='" + visitTime + '\'' +
                '}';
    }
}
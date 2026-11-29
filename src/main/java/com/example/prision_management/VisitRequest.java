package com.example.prision_management;

import java.time.LocalDate;

public class VisitRequest {


    private String requestId;
    private String prisonerId;
    private String purpose;
    private LocalDate requestDate;
    private String status;




    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getPrisonerId() {
        return prisonerId;
    }

    public void setPrisonerId(String prisonerId) {
        this.prisonerId = prisonerId;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public VisitRequest(String requestId, String prisonerId, String purpose, LocalDate requestDate) {
        this.requestId = requestId;
        this.prisonerId = prisonerId;
        this.purpose = purpose;
        this.requestDate = requestDate;
        this.status = "Pending";
    }
    public boolean validate() {
        if (prisonerId == null || prisonerId.isBlank()) {
            return false;
        }
        if (purpose == null || purpose.isBlank()) {
            return false;
        }
        if (requestDate == null || requestDate.isBefore(LocalDate.now())) {
            return false;
        }
        return true;
    }

    public boolean submit() {
        if (!validate()) {
            return false;
        }
        status = "PENDING";
        return true;
    }

    @Override
    public String toString() {
        return "VisitRequest{" +
                "requestId='" + requestId + '\'' +
                ", prisonerId='" + prisonerId + '\'' +
                ", purpose='" + purpose + '\'' +
                ", requestDate=" + requestDate +
                ", status='" + status + '\'' +
                '}';
    }
}


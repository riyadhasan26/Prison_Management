package com.example.prision_management;

public class VisitNotification {

    private String requestId;
    private String type;

    public VisitNotification(String requestId, String type) {
        this.requestId = requestId;
        this.type = type;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "VisitNotification{" +
                "requestId='" + requestId + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
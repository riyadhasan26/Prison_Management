package com.example.prision_management;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class VisitingSlot {

    private String slotId;
    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean available;

    public VisitingSlot(String slotId, String dayOfWeek, LocalTime startTime, LocalTime endTime) {
        this.slotId = slotId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.available = true;
    }

    public String getSlotId() {
        return slotId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getAvailability() {
        if (available) {
            return "Available";
        }
        return "Booked";
    }

    public void markBooked() {
        available = false;
    }

    public static List<VisitingSlot> getAvailableSlots(List<VisitingSlot> allSlots) {
        List<VisitingSlot> result = new ArrayList<>();
        for (VisitingSlot slot : allSlots) {
            if (slot.isAvailable()) {
                result.add(slot);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "VisitingSlot{" +
                "slotId='" + slotId + '\'' +
                ", dayOfWeek='" + dayOfWeek + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", available=" + available +
                '}';
    }
}

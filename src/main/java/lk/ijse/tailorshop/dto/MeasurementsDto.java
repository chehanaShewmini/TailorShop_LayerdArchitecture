package lk.ijse.tailorshop.dto;

import java.io.Serializable;

public class MeasurementsDto implements Serializable {
    private String measurementId;
    private String customerId;
    private double chest;
    private double waist;
    private double hip;
    private double shoulder;
    private double sleeveLength;
    private double length;
    private double neck;
    private String notes;

    public MeasurementsDto(String measurementId, String customerId, double chest, double waist, double hip,
                           double shoulder, double sleeveLength, double length, double neck, String notes) {
        this.measurementId = measurementId;
        this.customerId = customerId;
        this.chest = chest;
        this.waist = waist;
        this.hip = hip;
        this.shoulder = shoulder;
        this.sleeveLength = sleeveLength;
        this.length = length;
        this.neck = neck;
        this.notes = notes;
    }

    public MeasurementsDto() {
    }

    public String getMeasurementId() {
        return measurementId;
    }

    public void setMeasurementId(String measurementId) {
        this.measurementId = measurementId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public double getChest() {
        return chest;
    }

    public void setChest(double chest) {
        this.chest = chest;
    }

    public double getWaist() {
        return waist;
    }

    public void setWaist(double waist) {
        this.waist = waist;
    }

    public double getHip() {
        return hip;
    }

    public void setHip(double hip) {
        this.hip = hip;
    }

    public double getShoulder() {
        return shoulder;
    }

    public void setShoulder(double shoulder) {
        this.shoulder = shoulder;
    }

    public double getSleeveLength() {
        return sleeveLength;
    }

    public void setSleeveLength(double sleeveLength) {
        this.sleeveLength = sleeveLength;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getNeck() {
        return neck;
    }

    public void setNeck(double neck) {
        this.neck = neck;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}

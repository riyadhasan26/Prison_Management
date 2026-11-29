package com.example.prision_management;

public class EntryRequirement {

    private String requiredDocuments;
    private String visitingRules;

    public EntryRequirement(String requiredDocuments, String visitingRules) {
        this.requiredDocuments = requiredDocuments;
        this.visitingRules = visitingRules;
    }

    public String getRequiredDocuments() {

        return requiredDocuments;
    }

    public void setRequiredDocuments(String requiredDocuments) {

        this.requiredDocuments = requiredDocuments;
    }

    public String getVisitingRules() {

        return visitingRules;
    }

    public void setVisitingRules(String visitingRules) {

        this.visitingRules = visitingRules;
    }

    public String getRequirements() {

        return "Required documents:\n" + requiredDocuments;
    }

    public String displayRules() {

        return "Visiting rules:\n" + visitingRules;
    }

    @Override
    public String toString() {
        return "EntryRequirement{" +
                "requiredDocuments='" + requiredDocuments + '\'' +
                ", visitingRules='" + visitingRules + '\'' +
                '}';
    }
}


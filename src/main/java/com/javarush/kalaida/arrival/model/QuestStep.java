package com.javarush.kalaida.arrival.model;

public class QuestStep {
    private String id;
    private String text;
    private String option1;
    private String option2;
    private String nextStepId1;
    private String nextStepId2;

    public QuestStep() {
    }

    public QuestStep(String id, String text, String option1, String option2, String nextStepId1, String nextStepId2) {
        this.id = id;
        this.text = text;
        this.option1 = option1;
        this.option2 = option2;
        this.nextStepId1 = nextStepId1;
        this.nextStepId2 = nextStepId2;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String getOption1() {
        return option1;
    }

    public String getOption2() {
        return option2;
    }

    public String getNextStepId1() {
        return nextStepId1;
    }

    public String getNextStepId2() {
        return nextStepId2;
    }

    @Override
    public String toString() {
        return "QuestStep{" +
                "id='" + id + '\'' +
                ", text='" + text + '\'' +
                ", option1='" + option1 + '\'' +
                ", option2='" + option2 + '\'' +
                ", nextStepId1='" + nextStepId1 + '\'' +
                ", nextStepId2='" + nextStepId2 + '\'' +
                '}';
    }
}

package model;

public class WorkoutPlan {

    private int planID;
    private int trainerID;
    private int memberID;
    private String exercises;
    private String duration;

    public WorkoutPlan(int planID, int trainerID, int memberID,
                       String exercises, String duration) {
        this.planID    = planID;
        this.trainerID = trainerID;
        this.memberID  = memberID;
        this.exercises = exercises;
        this.duration  = duration;
    }

    public int    getPlanID()    { return planID; }
    public int    getTrainerID() { return trainerID; }
    public int    getMemberID()  { return memberID; }
    public String getExercises() { return exercises; }
    public String getDuration()  { return duration; }

    public void setPlanID(int planID)          { this.planID = planID; }
    public void setTrainerID(int trainerID)    { this.trainerID = trainerID; }
    public void setMemberID(int memberID)      { this.memberID = memberID; }
    public void setExercises(String exercises) { this.exercises = exercises; }
    public void setDuration(String duration)   { this.duration = duration; }
}
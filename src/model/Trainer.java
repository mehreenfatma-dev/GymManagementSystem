package model;

public class Trainer {

    private int trainerID;
    private String name;
    private String schedule;

    
    public Trainer(int trainerID, String name, String schedule) {
        this.trainerID = trainerID;
        this.name      = name;
        this.schedule  = schedule;
    }

    public int    getTrainerID() { return trainerID; }
    public String getName()      { return name; }
    public String getSchedule()  { return schedule; }

   
    public void setTrainerID(int trainerID)    { this.trainerID = trainerID; }
    public void setName(String name)           { this.name = name; }
    public void setSchedule(String schedule)   { this.schedule = schedule; }
}
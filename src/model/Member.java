package model;

public class Member {

    
    private int memberID;
    private String name;
    private int age;
    private String contact;
    private String membershipType;
    private String feeStatus;

    public Member(int memberID, String name, int age, 
                  String contact, String membershipType, String feeStatus) {
        this.memberID       = memberID;
        this.name           = name;
        this.age            = age;
        this.contact        = contact;
        this.membershipType = membershipType;
        this.feeStatus      = feeStatus;
    }

    public int    getMemberID()       { return memberID; }
    public String getName()           { return name; }
    public int    getAge()            { return age; }
    public String getContact()        { return contact; }
    public String getMembershipType() { return membershipType; }
    public String getFeeStatus()      { return feeStatus; }

    public void setMemberID(int memberID)             { this.memberID = memberID; }
    public void setName(String name)                   { this.name = name; }
    public void setAge(int age)                        { this.age = age; }
    public void setContact(String contact)             { this.contact = contact; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }
    public void setFeeStatus(String feeStatus)         { this.feeStatus = feeStatus; }
}
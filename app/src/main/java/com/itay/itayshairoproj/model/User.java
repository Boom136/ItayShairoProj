package com.itay.itayshairoproj.model;

public class User {
    public enum UserRole
    {
        MEMBER,          // מזמין ציוד (חניך/צוות)
        WAREHOUSE_STAFF  // צוות מחסן (מחסנאי)
    }

    private String uid;
    private String email;
    private String fullName;
    private String ageGroup;
    private UserRole role;

    // בנאי ריק (חובה עבור Firebase)
    public User() {
        this.role = UserRole.MEMBER;
    }

    public User(String uid, String email, String fullName, String ageGroup, UserRole role) {
        this.uid = uid;
        this.email = email;
        this.fullName = fullName;
        this.ageGroup = ageGroup;
        this.role = role;
    }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAgeGroup() { return ageGroup; }
    public void setAgeGroup(String ageGroup) { this.ageGroup = ageGroup; }

    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }


    @Override
    public String toString() {
        return "User{" +
                "uid='" + uid + '\'' +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", ageGroup='" + ageGroup + '\'' +
                ", role=" + role +
                '}';
    }
}



package com.itay.itayshairoproj.model;

public class Group
{
    private String groupId;
    private String groupName;
    private String createdBy;

    // בנאי ריק
    public Group() {}

    public Group(String groupId, String groupName, String createdBy) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.createdBy = createdBy;
    }

    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    @Override
    public String toString() {
        return "Group{" +
                "groupId='" + groupId + '\'' +
                ", groupName='" + groupName + '\'' +
                ", createdBy='" + createdBy + '\'' +
                '}';
    }
}


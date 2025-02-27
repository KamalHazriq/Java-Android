package com.example.myapi_a189646;

public class Member {

    String matrix;
    String name;
    String clubID;
    String status;
    String id;

    public Member(String matrix, String name, String clubID, String status, String id) {
        this.matrix = matrix;
        this.name = name;
        this.clubID = clubID;
        this.status = status;
        this.id = id;
    }

    public String getMatrix() {
        return matrix;
    }

    public void setMatrix(String matrix) {
        this.matrix = matrix;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClubID() {
        return clubID;
    }

    public void setClubID(String clubID) {
        this.clubID = clubID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

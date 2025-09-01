package com.practice.MiniExceptionHandler.entity;

public class User {
    private String id;
    private String name;
    private String mailId;

    public User(String id, String name, String mailId) {
        this.id = id;
        this.name = name;
        this.mailId = mailId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }
}

package org.example.model.entity;

public class User {
    public enum Role {ADMIN , RECEPTIONIST}

    private int id;
    private String name;
    private String email;
    private Role role;
}

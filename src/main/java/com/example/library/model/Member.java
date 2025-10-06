package com.example.library.model;

import java.util.Objects;
import java.util.UUID;

public class Member {
    private final String id;
    private String name;

    public Member(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = Objects.requireNonNull(name);
    }

    public Member(String id, String name) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    @Override
    public String toString() {
        return String.format("Member[%s] %s", id, name);
    }
}

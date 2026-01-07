package com.codegnan.model;

public class CricketPlayer {

    private int id;
    private String name;
    private String role;
    private int matches;
    private int runs;
    private int wickets;

    public CricketPlayer() {}

    public CricketPlayer(int id, String name, String role,
                         int matches, int runs, int wickets) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.matches = matches;
        this.runs = runs;
        this.wickets = wickets;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public int getMatches() { return matches; }
    public void setMatches(int matches) { this.matches = matches; }

    public int getRuns() { return runs; }
    public void setRuns(int runs) { this.runs = runs; }

    public int getWickets() { return wickets; }
    public void setWickets(int wickets) { this.wickets = wickets; }
}

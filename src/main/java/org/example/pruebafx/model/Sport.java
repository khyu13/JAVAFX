package org.example.pruebafx.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sports")
public class Sport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "sport", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Court> courts = new ArrayList<>();

    public Sport() {}

    public Sport(String name) {
        this.name = name;
    }

    public int getId()              { return id; }
    public String getName()         { return name; }
    public List<Court> getCourts()  { return courts; }

    public void setName(String name)        { this.name = name; }
    public void setCourts(List<Court> c)    { this.courts = c; }

    @Override
    public String toString() { return name; }
}
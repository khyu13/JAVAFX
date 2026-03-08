package org.example.pruebafx.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column
    private String phone;

    @Column(nullable = false)
    private String password;

    // FAVORITOS (relación muchos a muchos con Court)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_favorites",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "court_id")
    )
    private List<Court> favoriteCourts = new ArrayList<>();


    // CONSTRUCTOR VACÍO (OBLIGATORIO PARA HIBERNATE)
    public User() {
    }

    public User(String name, String email, String phone, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    // GETTERS

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public List<Court> getFavoriteCourts() {
        return favoriteCourts;
    }

    // SETTERS

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFavoriteCourts(List<Court> favoriteCourts) {
        this.favoriteCourts = favoriteCourts;
    }

    // MÉTODOS AUXILIARES PARA FAVORITOS

    public void addFavoriteCourt(Court court) {
        if (!favoriteCourts.contains(court)) {
            favoriteCourts.add(court);
        }
    }

    public void removeFavoriteCourt(Court court) {
        favoriteCourts.remove(court);
    }
}
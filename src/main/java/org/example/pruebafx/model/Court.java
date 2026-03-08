package org.example.pruebafx.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courts")
public class Court {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sport_id", nullable = false)
    private Sport sport;

    @Column(name = "price_per_hour", nullable = false)
    private double pricePerHour;

    @Column(name = "address")
    private String address;

    @Column(name = "status")
    private String status;

    @Column(name = "image_file")
    private String imageFile;

    // CONSTRUCTOR SIN ARGUMENTOS (OBLIGATORIO)
    public Court() {}

    public Court(String name, Sport sport, double pricePerHour,
                 String address, String status, String imageFile) {
        this.name = name;
        this.sport = sport;
        this.pricePerHour = pricePerHour;
        this.address = address;
        this.status = status;
        this.imageFile = imageFile;
    }

    public int getId()              { return id; }
    public String getName()         { return name; }
    public Sport getSportObj()      { return sport; }
    public String getSport()        { return sport != null ? sport.getName() : ""; }
    public double getPricePerHour() { return pricePerHour; }
    public String getAddress()      { return address; }
    public String getStatus()       { return status; }
    public String getImageFile()    { return imageFile; }

    public void setName(String name)           { this.name = name; }
    public void setSport(Sport sport)          { this.sport = sport; }
    public void setPricePerHour(double price)  { this.pricePerHour = price; }
    public void setAddress(String address)     { this.address = address; }
    public void setStatus(String status)       { this.status = status; }
    public void setImageFile(String imageFile) { this.imageFile = imageFile; }
}
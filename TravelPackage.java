package com.travel.model;

import java.math.BigDecimal;

public class TravelPackage {
    private long id;
    private String title, destination, description, imageUrl;
    private int durationDays, availableSeats;
    private BigDecimal price;

    public TravelPackage(long id, String title, String destination, String description,
                         int durationDays, BigDecimal price, String imageUrl, int availableSeats) {
        this.id=id; this.title=title; this.destination=destination; this.description=description;
        this.durationDays=durationDays; this.price=price; this.imageUrl=imageUrl; this.availableSeats=availableSeats;
    }
    public long getId(){return id;}
    public String getTitle(){return title;}
    public String getDestination(){return destination;}
    public String getDescription(){return description;}
    public String getImageUrl(){return imageUrl;}
    public int getDurationDays(){return durationDays;}
    public int getAvailableSeats(){return availableSeats;}
    public BigDecimal getPrice(){return price;}
}

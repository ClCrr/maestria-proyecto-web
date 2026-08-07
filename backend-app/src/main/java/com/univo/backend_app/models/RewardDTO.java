package com.univo.backend_app.models;

import jakarta.persistence.*;

@Entity
@Table(name = "rewards")
public class RewardDTO {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String item;


    @Column(nullable = false)
    private int ducats;


    @Column(nullable = false)
    private String rarity;


    @Column(nullable = false)
    private double chance;



    public RewardDTO() {
    }


    public RewardDTO(
            String item,
            int ducats,
            String rarity,
            double chance
    ) {
        this.item = item;
        this.ducats = ducats;
        this.rarity = rarity;
        this.chance = chance;
    }



    public Long getId() {
        return id;
    }


    public String getItem() {
        return item;
    }


    public void setItem(String item) {
        this.item = item;
    }


    public int getDucats() {
        return ducats;
    }


    public void setDucats(int ducats) {
        this.ducats = ducats;
    }


    public String getRarity() {
        return rarity;
    }


    public void setRarity(String rarity) {
        this.rarity = rarity;
    }


    public double getChance() {
        return chance;
    }


    public void setChance(double chance) {
        this.chance = chance;
    }

}
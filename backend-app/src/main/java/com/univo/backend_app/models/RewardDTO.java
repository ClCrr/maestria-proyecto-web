package com.univo.backend_app.models;

public class    RewardDTO {

    private String item;
    private int ducats;
    private String rarity;
    private double chance;

    public RewardDTO() {
    }

    public RewardDTO(String item, int ducats, String rarity, double chance) {
        this.item = item;
        this.ducats = ducats;
        this.rarity = rarity;
        this.chance = chance;
    }

    // getters y setters
    public String getItem() {
        return item;
    }

    public int getDucats() {
        return ducats;
    }

    public String getRarity() {
        return rarity;
    }

    public double getChance() {
        return chance;
    }
}
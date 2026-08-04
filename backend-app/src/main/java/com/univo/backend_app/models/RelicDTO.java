package com.univo.backend_app.models;

import java.util.List;

public class RelicDTO {

    private String name;
    private String era;
    private List<RewardDTO> reward  s;

    public RelicDTO() {
    }

    public RelicDTO(String name, String era, List<RewardDTO> rewards) {
        this.name = name;
        this.era = era;
        this.rewards = rewards;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEra() {
        return era;
    }

    public void setEra(String era) {
        this.era = era;
    }

    public List<RewardDTO> getRewards() {
        return rewards;
    }

    public void setRewards(List<RewardDTO> rewards) {
        this.rewards = rewards;
    }
}

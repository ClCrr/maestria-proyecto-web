package com.univo.backend_app.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "relics")
public class RelicDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String era;


    @OneToMany(
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JoinColumn(name = "relic_id")
    private List<RewardDTO> rewards;


    public RelicDTO() {
    }


    public RelicDTO(String name, String era, List<RewardDTO> rewards) {
        this.name = name;
        this.era = era;
        this.rewards = rewards;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEra() {
        return era;
    }

    public List<RewardDTO> getRewards() {
        return rewards;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setEra(String era) {
        this.era = era;
    }

    public void setRewards(List<RewardDTO> rewards) {
        this.rewards = rewards;
    }
}
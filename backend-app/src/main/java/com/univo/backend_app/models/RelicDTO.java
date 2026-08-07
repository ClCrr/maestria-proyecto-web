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
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    @JoinColumn(name = "relic_id")
    private List<RewardDTO> rewards;


    public RelicDTO() {
    }


    public Long getId() {
        return id;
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
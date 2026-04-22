package com.agri.farmcore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "farm_plots")
public class FarmPlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double areaAcres;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "farmer_id")
    private Farmer farmer;

    protected FarmPlot() {
    }

    public FarmPlot(String name, Double areaAcres, Farmer farmer) {
        this.name = name;
        this.areaAcres = areaAcres;
        this.farmer = farmer;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getAreaAcres() {
        return areaAcres;
    }

    public Farmer getFarmer() {
        return farmer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAreaAcres(Double areaAcres) {
        this.areaAcres = areaAcres;
    }

    public void setFarmer(Farmer farmer) {
        this.farmer = farmer;
    }
}

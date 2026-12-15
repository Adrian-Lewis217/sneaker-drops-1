package com.pluralsight.sneakerdrops.models;

import java.util.ArrayList;
import java.util.List;

public class Brand {
    private int brandId;
    private String name;
    private List<Headquarters> headquarters;

    public Brand() {
    }

    public Brand(int brandId, String name, List<Headquarters> headquarters) {
        this.brandId = brandId;
        this.name = name;
        this.headquarters = new ArrayList<>();
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Headquarters> getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(List<Headquarters> headquarters) {
        this.headquarters = headquarters;
    }
}

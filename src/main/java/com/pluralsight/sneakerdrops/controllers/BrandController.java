package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Headquarters;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/brads")
public class BrandController {

    public List<Brand> getAll(){
        List<Brand> brands = new ArrayList<>();
        brands.add(new Brand(1,"Nike",new Headquarters("Beaverton","United States")));
    }
}

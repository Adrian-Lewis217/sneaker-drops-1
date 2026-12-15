package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Headquarters;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/brads")
public class BrandController {

    public List<Headquarters> getAll(){

    }
}

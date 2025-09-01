package com.batal.demo.archunit.controllers;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.batal.demo.archunit.models.dtos.ThingDTO;

public class ThingsControllerTest {

    static ThingsController controller;

    @BeforeAll static void setup(){
        controller = new ThingsController();
    }

    @Test
    void checkGetAllGood() {
        List<ThingDTO> things = controller.getAll();
    }
}

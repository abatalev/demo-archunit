package com.batal.demo.archunit.controllers;

import java.util.Collections;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.batal.demo.archunit.models.dtos.ThingDTO;
import com.batal.demo.archunit.models.entities.Thing;

@RestController
public class ThingsController {

    @GetMapping("/things/good")
    List<ThingDTO> getAll() {
        return Collections.emptyList();
    }

    @GetMapping("/things/bad")
    List<Thing> getAllBad() {
        return Collections.emptyList();
    }

    @SuppressWarnings("rawtypes")
    @GetMapping("/things/verybad")
    List getAllVeryBad() {
        return Collections.emptyList();
    }

    @GetMapping("/things/good/{id}")
    ThingDTO get(@PathVariable String id) {
        return new ThingDTO();
    }

    @GetMapping("/things/good/{id}/count")
    int getCount(@PathVariable String id) {
        return 42;
    }

    @PostMapping("/things/good/")
    void postGood(@RequestBody ThingDTO thing) {

    }

    @GetMapping("/things/bad/{id}")
    Thing getBad(@PathVariable String id) {
        return new Thing();
    }

    @PostMapping("/things/bad/")
    Thing postBad(@RequestBody ThingDTO thing) {
        return null;
    }
}

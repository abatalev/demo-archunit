package com.batal.demo.archunit.models.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Thing {
    @Id
    String id;
    String label;
}

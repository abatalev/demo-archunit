package com.batal.demo.archunit.archunit;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;


import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import org.springframework.web.bind.annotation.RestController;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import jakarta.persistence.Entity;

@AnalyzeClasses(packages = "com.batal.demo")
public class SimpleArchUnitTest {

    private static final String CONTROLLER_SUFFIX = "Controller";
    final static String DTO_SUFFIX = "DTO";
    final static String ENTITY_PACKAGE_NAME = "..entities..";
    final static String CONTROLLERS_PACKAGE_NAME = "..controllers..";
    final static String DTO_PACKAGE_NAME = "..dtos..";

    // DTO
    @ArchTest
    public static final ArchRule checkDtosPackage = classes()
            .that().haveSimpleNameEndingWith(DTO_SUFFIX)
            .should().resideInAnyPackage(DTO_PACKAGE_NAME)
            .because("DTOs should be grouped together in a DTO-specific package");

    @ArchTest
    public static final ArchRule dtosShouldBeRecords = classes()
            .that().haveSimpleNameEndingWith("DTO")
            .should().beRecords()
            .because("DTOs should be immutable");

    // ENTITY
    @ArchTest
    static ArchRule checkEntitiesPackage = classes()
            .that().areMetaAnnotatedWith(Entity.class)
            .should().resideInAnyPackage(ENTITY_PACKAGE_NAME);

    // REST CONTROLLER
    @ArchTest
    static ArchRule checkControllersPackage = classes()
            .that().areMetaAnnotatedWith(RestController.class)
            .should().resideInAnyPackage(CONTROLLERS_PACKAGE_NAME);

    @ArchTest
    public static final ArchRule controllersShouldNotRelyOnEntities = noClasses()
        .that().areMetaAnnotatedWith(RestController.class)
        .should().dependOnClassesThat().areMetaAnnotatedWith(Entity.class)
        .because("controllers should use DTOs in stead of entities");

    @ArchTest
    public static final ArchRule checkContollersSuffix = classes()
            .that().areMetaAnnotatedWith(RestController.class)
            .should().haveSimpleNameEndingWith(CONTROLLER_SUFFIX);
}


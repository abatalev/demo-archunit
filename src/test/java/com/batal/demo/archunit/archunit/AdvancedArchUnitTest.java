package com.batal.demo.archunit.archunit;


import java.util.List;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.methods;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaMethod;
import com.tngtech.archunit.core.domain.JavaParameterizedType;
import com.tngtech.archunit.core.domain.JavaType;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;

import jakarta.persistence.Entity;

@AnalyzeClasses(packages = "com.batal.demo")
public class AdvancedArchUnitTest {

    final static String DTO_SUFFIX = "DTO";

    // @GetMapping("/api") BadEntity getEntity(id){...}
    @ArchTest
    public static final ArchRule checkContollersGetWithListReturn = methods()
            .that().areAnnotatedWith(GetMapping.class)
            // .and().doNotHaveRawReturnType(List.class)
            .should().haveRawReturnType(DescribedPredicate.describe("with Entity annotation", javaClass -> {
                return !javaClass.isAnnotatedWith(Entity.class);
            }));

    // Check @GetMapping("/api/") List<BadEntity> getEntities(){...}
    @ArchTest
    public static final ArchRule checkContollersGetReturn = methods()
            .that().areAnnotatedWith(GetMapping.class)
            .and().haveRawReturnType(List.class)
            .should(new ArchCondition<JavaMethod>("does not have annotaion Entity") {
                @Override
                public void check(JavaMethod method, ConditionEvents events) {
                    JavaType returnType = method.getReturnType();
                    if (returnType instanceof JavaParameterizedType) {
                        JavaParameterizedType parameterizedType = (JavaParameterizedType) returnType;
                        List<JavaType> typeArguments = parameterizedType.getActualTypeArguments();
                        if (!typeArguments.isEmpty() && typeArguments.get(0) instanceof JavaClass) {
                            JavaClass genericArgumentClass = (JavaClass) typeArguments.get(0);
                            if (genericArgumentClass.isAnnotatedWith(Entity.class)) {
                                events.add(SimpleConditionEvent.violated(method,
                                    "Method " + method.getFullName()
                                            + " used class " + parameterizedType.getName() + " with annotation Entity"));
                            }
                        }
                    } else {
                        String message = String.format("Method %s returns a List but is not a parameterized type (e.g., List<T>)",
                            method.getFullName());
                        events.add(SimpleConditionEvent.violated(method, message));
                    }
                }
            });

    @ArchTest
    public static final ArchRule checkContollersPostParameters = methods()
            .that().areAnnotatedWith(PostMapping.class)
            .should(new ArchCondition<JavaMethod>("does not have Entity in parameters") {
                @Override
                public void check(JavaMethod method, ConditionEvents events) {
                    for (JavaClass rawParameterType : method.getRawParameterTypes()) {
                        if (rawParameterType.isAnnotatedWith(Entity.class)) {
                            events.add(SimpleConditionEvent.violated(method,
                                    "Method " + method.getFullName()
                                            + " has Entity in parameter '" + rawParameterType + "'"));
                        }
                    }
                }
            });

    // TODO @PostMapping
    @ArchTest
    public static final ArchRule checkContollersPostReturn = methods()
            .that().areAnnotatedWith(PostMapping.class)
            .and().doNotHaveRawReturnType(List.class)
            .should(new ArchCondition<JavaMethod>("have type ending with '" + DTO_SUFFIX + "'") {
                @Override
                public void check(JavaMethod method, ConditionEvents events) {
                    //  Type genericReturnType = method.reflect().getGenericReturnType();
                    // if (!genericReturnType.getClass()..isAnnotatedWith(Entity.class)) {
                    // events.add(SimpleConditionEvent.violated(method,
                    // "Method " + method.getFullName()
                    // + " returns type does not end with '" + DTO_SUFFIX + "'"));
                    // }
                }
            });

}

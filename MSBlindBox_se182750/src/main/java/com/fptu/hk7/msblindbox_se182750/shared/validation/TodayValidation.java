package com.fptu.hk7.msblindbox_se182750.shared.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ReleaseDateTodayValidator.class)
public @interface TodayValidation
{
    String message() default "Release day must be today";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

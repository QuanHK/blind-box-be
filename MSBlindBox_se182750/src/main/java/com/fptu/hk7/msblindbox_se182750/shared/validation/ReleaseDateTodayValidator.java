package com.fptu.hk7.msblindbox_se182750.shared.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class ReleaseDateTodayValidator implements ConstraintValidator<TodayValidation, LocalDate> {
    @Override
    public boolean isValid(LocalDate localDate, ConstraintValidatorContext constraintValidatorContext) {
        return localDate != null &&  LocalDate.now().equals(localDate);
    }
}

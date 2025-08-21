package org.fraydev.querymanagement.application.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FormatValidator implements ConstraintValidator<ValidFormat, String> {
    private String pattern;

    @Override
    public void initialize(ValidFormat constraintAnnotation) {
        this.pattern = constraintAnnotation.pattern();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value.matches(pattern);
    }
}

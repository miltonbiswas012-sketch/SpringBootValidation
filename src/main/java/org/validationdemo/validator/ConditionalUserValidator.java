package org.validationdemo.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;

public class ConditionalUserValidator implements ConstraintValidator<ConditionalUserType, String> {

    @Override
    public boolean isValid(String type, ConstraintValidatorContext context) {
       List<String> typeList = Arrays.asList("Indian");
       return typeList.contains(type);
    }
}

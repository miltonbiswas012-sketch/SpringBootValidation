package org.validationdemo.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ConditionalUserValidator.class)
public @interface ConditionalUserType {
    public String message() default "Invalid Nationality";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

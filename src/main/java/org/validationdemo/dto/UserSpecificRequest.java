package org.validationdemo.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.validationdemo.validator.ConditionalUserType;

@Data
@Getter
@Setter
public class UserSpecificRequest {
    @ConditionalUserType
    private String nationality;
}

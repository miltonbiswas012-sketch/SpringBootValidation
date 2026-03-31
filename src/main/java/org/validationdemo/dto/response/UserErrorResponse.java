package org.validationdemo.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@Builder
public class UserErrorResponse {
    private String status;
    private String timeStamp;
    private String message;
}

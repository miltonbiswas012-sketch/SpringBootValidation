package org.validationdemo.util;

import org.springframework.stereotype.Service;
import org.validationdemo.dto.User;
import org.validationdemo.dto.response.UserErrorResponse;

import java.time.LocalDateTime;

@Service
public class UserUtil {

    public UserErrorResponse getErrorDetails(String message){

        UserErrorResponse userErrorResponse = UserErrorResponse.builder()
                .status("FAILD")
                .timeStamp(LocalDateTime.now().toString())
                .message(message)
                .build();

        return userErrorResponse;

    }
}

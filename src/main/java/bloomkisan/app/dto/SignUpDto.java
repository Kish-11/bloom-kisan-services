package bloomkisan.app.dto;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SignUpDto {
    private UUID id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String userName;
    private Boolean isSuccess;
    private String error;
}

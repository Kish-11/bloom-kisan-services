package bloomkisan.app.request;

import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignUpRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @NumberFormat
    private Integer phoneNumber;
     
    @NotBlank
    private String userName;
    
    @NotBlank
    private String password;

}

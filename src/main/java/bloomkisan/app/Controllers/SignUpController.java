package bloomkisan.app.Controllers;

import org.springframework.web.bind.annotation.RestController;

import bloomkisan.app.Controllers.request.SignUpRequest;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api")
public class SignUpController {
    @PostMapping(value = "/signUp",consumes = MediaType.APPLICATION_JSON_VALUE,produces = MediaType.APPLICATION_JSON_VALUE)
    public SignUpRequest postMethodName(@RequestBody SignUpRequest signUpEntity) {
        System.out.println("successfully recieved the request" + signUpEntity);
        
        return signUpEntity;
    }
    
}

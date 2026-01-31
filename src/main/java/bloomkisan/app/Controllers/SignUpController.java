package bloomkisan.app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bloomkisan.app.dto.SignUpDto;
import bloomkisan.app.model.User;
import bloomkisan.app.repository.UserRepo;
import bloomkisan.app.request.SignUpRequest;
import bloomkisan.app.service.AuthService;


@RestController
@RequestMapping("/api")
public class SignUpController {

    @Autowired
    private AuthService authService;
    
    @PostMapping(value = "/signUp",consumes = MediaType.APPLICATION_JSON_VALUE,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SignUpDto> postMethodName(@RequestBody SignUpRequest signUpEntity) {
        return ResponseEntity.status(HttpStatus.OK).body(authService.signUpUser(signUpEntity));
    }
    
}

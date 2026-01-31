package bloomkisan.app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bloomkisan.app.model.user;
import bloomkisan.app.repository.UserRepo;


@RestController
@RequestMapping("/api")
public class SignUpController {

    @Autowired
    private  UserRepo userRepo;

    @PostMapping(value = "/signUp",consumes = MediaType.APPLICATION_JSON_VALUE,produces = MediaType.APPLICATION_JSON_VALUE)
    public user postMethodName(@RequestBody user signUpEntity) {
        System.out.println("successfully recieved the request" + signUpEntity);
        userRepo.save(signUpEntity);
        return signUpEntity;
    }
    
}

package bloomkisan.app.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import bloomkisan.app.dto.SignUpDto;
import bloomkisan.app.model.User;
import bloomkisan.app.repository.UserRepo;
import bloomkisan.app.request.SignUpRequest;


@Service
public class AuthService {
    
    
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public SignUpDto signUpUser(SignUpRequest signUpRequest){
        try{
            if(userRepo.existsByEmail(signUpRequest.getEmail())){
                throw new Exception("Email already in use");
            }
            User user = requestToUser(signUpRequest);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            //User savedUser = userRepo.save(user);
            SignUpDto signUpDto = signInUser(userRepo.save(user));
            signUpDto.setIsSuccess(true);
            return signUpDto;
        }catch(Exception e){
            SignUpDto signUpDto = new SignUpDto();
            signUpDto.setIsSuccess(false);
            signUpDto.setError(e.getMessage());
            return signUpDto;
        }
    }


    public User requestToUser(SignUpRequest signUpRequest){
        User user = new User();
        user.setFullName(signUpRequest.getFullName());
        user.setEmail(signUpRequest.getEmail());
        user.setPhoneNumber(String.valueOf(signUpRequest.getPhoneNumber()));
        user.setUserName(signUpRequest.getUserName());
        user.setPassword(signUpRequest.getPassword());
        return user;
    }

    public SignUpDto signInUser(User user){
        SignUpDto signUpDto = new SignUpDto();
        signUpDto.setFullName(user.getFullName());
        signUpDto.setEmail(user.getEmail());
        signUpDto.setPhoneNumber(user.getPhoneNumber());
        signUpDto.setUserName(user.getUserName());
        signUpDto.setId(user.getId());
        return signUpDto;
    }
    
}

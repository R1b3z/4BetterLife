package dev.afonsoribeiro.betterlifeapi.user;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public UUID getOrCreateUserId(Jwt jwt){
        String externalId = jwt.getSubject();
        String email = jwt.getClaimAsString("email");

        return userRepository.findByExternalId(externalId).orElseGet(()
                -> userRepository.save(new User(externalId, email))).getId();
    }

}

package at.spengergasse.server.api;


import at.spengergasse.server.entities.User;
import at.spengergasse.server.repositories.UserRepository;
import at.spengergasse.server.security.ForbiddenException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoginController {
    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    record LoginRequest(String email, String password) {}

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request){
        User existent = userRepository.findByEmailAndPassword(request.email(), request.password())
                .orElseThrow(()->new ForbiddenException("login failed"));
        return existent;
    }

    @GetMapping("/user")
    public User getUser(@AuthenticationPrincipal UserDetails user) {
        return userRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new ForbiddenException("User not found"));
    }
}

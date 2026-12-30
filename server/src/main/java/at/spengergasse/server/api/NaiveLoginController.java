package at.spengergasse.server.api;


import at.spengergasse.server.entities.User;
import at.spengergasse.server.repositories.UserRepository;
import at.spengergasse.server.security.ForbiddenException;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class NaiveLoginController {
    private final UserRepository userRepository;

    public NaiveLoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    record LoginRequest(String email, String password) {}

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request, HttpSession session){
        User existent = userRepository.findByEmailAndPassword(request.email(), request.password())
                .orElseThrow(()->new ForbiddenException("login failed"));
        session.setAttribute("user", existent.getId());
        return existent;
    }
}

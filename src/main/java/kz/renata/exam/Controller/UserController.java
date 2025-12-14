package kz.renata.exam.Controller;

import kz.renata.exam.Models.User;
import kz.renata.exam.Service.Impl.UserService;
import kz.renata.exam.Service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {
    private final UserService userService;
    private final ItemService itemService;

    @PostMapping("/registr")
    public String register(@RequestBody User user){
        userService.registr(user);
        return "registration successful";
    }

    @GetMapping("/items")
    @PreAuthorize("hasAnyAuthority('ROLE_USER')")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(itemService.getAll(), HttpStatus.OK);
    }
}

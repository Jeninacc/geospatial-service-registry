package geoservice.restController;


import geoservice.model.User;
import geoservice.service.UserService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.validation.annotation.Validated;


@RestController
@RequestMapping("/users")
@Validated

public class UserRestController {

    @Autowired
    UserService userService;


    @PostMapping
    public User create(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.getAllUsers();
    }

    @PatchMapping("/{id}")
    public User update(@Valid @PathVariable String id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        userService.deleteUser(id);
    }


    @GetMapping("/search")
    public List<User> search(
            @RequestParam @Min(-90) @Max(90) double lat,
            @RequestParam @Min(-180) @Max(180) double lng
    ) {
        return userService.findProviders(lat, lng);
    }
}


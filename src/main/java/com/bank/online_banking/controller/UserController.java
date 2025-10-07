package com.bank.online_banking.controller;


import com.bank.online_banking.dto.UserRequest;
import com.bank.online_banking.dto.UserResponse;
import com.bank.online_banking.dto.UserUpdateRequest;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.bank.online_banking.service.UserService;
import com.bank.online_banking.model.User;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) {
        this.service = service;
    }


//    @PostMapping
//    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest userRequest) {
//        UserResponse saved = service.create(userRequest);
//        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
//    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest userRequest) {
        UserResponse saved = service.create(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


//    @GetMapping("/{id}")
//    public ResponseEntity<User> get(@PathVariable Long id) {
//        return service.getById(id)
//                .map(u -> ResponseEntity.ok(u))
//                .orElse(ResponseEntity.notFound().build());
//    }
@GetMapping("/{id}")
public ResponseEntity<UserResponse> get(@PathVariable Long id) {
    UserResponse user = service.getById(id);
//    if (user != null) {
//        return ResponseEntity.ok(user);
//    } else {
//        return ResponseEntity.notFound().build();
//    }
    return ResponseEntity.ok(user);
}


//    @GetMapping
//    public List<User> all() { return service.getAll(); }
@GetMapping
public List<UserResponse> all() {
    return service.getAll();
}

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id,
                                               @Valid @RequestBody UserUpdateRequest updateRequest) {
        UserResponse updated = service.update(id, updateRequest);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}

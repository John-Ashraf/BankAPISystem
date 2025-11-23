package com.example.banksystem.Controllers;

import com.example.banksystem.DTO.UserDto;
import com.example.banksystem.Models.Account;
import com.example.banksystem.Models.User;
import com.example.banksystem.Repositories.UserRepository;
import com.example.banksystem.Services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto, BindingResult bindingResult) throws Exception {
        return new ResponseEntity<>(userService.createUser(userDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserDetails(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(userService.getUserDetails(id));
    }

    @PutMapping("/{id}/branch")
    public ResponseEntity<User> linkUserToBranch(
            @PathVariable Long id,
            @RequestParam String branchName
    ) {
        try {
            ResponseEntity.ok(userService.linkUserToBranch(id, branchName));
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        ResponseEntity.ok();
        return null;
    }

    @GetMapping("/{id}/accounts")
    public ResponseEntity<List<Account>> getUserAccounts(@PathVariable Long id) throws Exception {
        try {
            ResponseEntity.ok(userService.getUserAccounts(id));
            return ResponseEntity.ok(userService.getUserAccounts(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

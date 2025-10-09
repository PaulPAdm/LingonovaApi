package io.github.paulpope.lingonova.adminapp.api.controllers;

import io.github.paulpope.lingonova.adminapp.api.dto.CreateUserRequest;
import io.github.paulpope.lingonova.adminapp.api.dto.NewUserResponse;
import io.github.paulpope.lingonova.adminapp.usecases.handlers.SignUpAdminHandler;
import io.github.paulpope.lingonova.adminapp.usecases.handlers.SignUpCreatorHandler;
import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.dto.UserDetails;
import io.github.paulpope.lingonova.auth.dto.UserSummary;
import io.github.paulpope.lingonova.adminapp.usecases.commands.SignUpAdminCommand;
import io.github.paulpope.lingonova.adminapp.usecases.commands.SignUpCreatorCommand;
import io.github.paulpope.lingonova.auth.usecases.commands.GetAllUsersQuery;
import io.github.paulpope.lingonova.auth.usecases.commands.GetUserByIdQuery;
import io.github.paulpope.lingonova.auth.usecases.handlers.GetAllUsersHandler;
import io.github.paulpope.lingonova.auth.usecases.handlers.GetUserByIdHandler;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/admin-app")
@RequiredArgsConstructor
public class AdminController {
    private final SignUpAdminHandler signUpAdminHandler;
    private final SignUpCreatorHandler signUpCreatorHandler;
    private final GetUserByIdHandler getUserByIdHandler;
    private final GetAllUsersHandler getAllUsersHandler;


    @PostMapping("/users/admins")
    public ResponseEntity<NewUserResponse> createAdmin(@RequestBody CreateUserRequest request){
        val command = new SignUpAdminCommand(request.email(), request.password());

        UserSummary userDto = signUpAdminHandler.handle(command);
        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/api/admin-app/users/{id}")
                .buildAndExpand(userDto.id())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(new NewUserResponse(userDto.id(), userDto.email(), request.password()));
    }

    @PostMapping("/users/creators")
    public ResponseEntity<NewUserResponse> createCreator(@RequestBody CreateUserRequest request){
        val command = new SignUpCreatorCommand(request.email(), request.password());

        UserSummary userDto = signUpCreatorHandler.handle(command);
        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/api/admin-app/users/{id}")
                .buildAndExpand(userDto.id())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(new NewUserResponse(userDto.id(), userDto.email(), request.password()));
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserDetails> getUser(@PathVariable Long id){
        val query = new GetUserByIdQuery(id);

        UserDetails response = getUserByIdHandler.handle(query);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserSummary>> getAllUsers(){
        val query = new GetAllUsersQuery();

        List<UserSummary> response = getAllUsersHandler.handle(query);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/users/{role}")
    public ResponseEntity<List<UserSummary>> getAllUsersByRole(@PathVariable int role) {
        val query = new GetAllUsersQuery(Role.values()[role]);

        List<UserSummary> response = getAllUsersHandler.handle(query);
        return ResponseEntity.ok().body(response);
    }
}

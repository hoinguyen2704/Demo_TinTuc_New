package doctintuc.com.websitedoctintuc.adapter.web.rest;

import doctintuc.com.websitedoctintuc.application.request.LoginRequest;
import doctintuc.com.websitedoctintuc.domain.dto.UserDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Validated
@Tag(name = "Users Resource")
public interface UserResource {

    @Operation(summary = "Create new user")
    @PostMapping("/no-auth/create-user")
    ResponseEntity<?> create(@RequestBody UserDTO userDTO, HttpServletRequest request);

    @Operation(summary = "Create new user by admin")
    @PostMapping("/admin/create-user-by-admin")
    ResponseEntity<?> createAccountByAdmin(@RequestBody UserDTO userDTO, HttpServletRequest request);

    @Operation(summary = "Get user by id")
    @GetMapping("/both/get-user/{id}")
    ResponseEntity<?> get(@PathVariable Integer id);

    @Operation(summary = "Update user")
    @PostMapping("/both/update-user/{userId}")
    ResponseEntity<?> update(@PathVariable("userId") Integer userId,
                             @RequestBody UserDTO userDTO, HttpServletRequest request);

    @Operation(summary = "Delete user by id")
    @PostMapping("/admin/delete-user/{id}")
    ResponseEntity<?> delete(@PathVariable Integer id);

    @Operation(summary = "Search all user")
    @GetMapping("/admin/search-all")
    ResponseEntity<?> searchAll(@RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
                                @RequestParam(name = "size", required = false, defaultValue = "10") Integer size);


    @Operation(summary = "Login")
    @PostMapping("/no-auth/login")
    ResponseEntity<?> login(@RequestBody LoginRequest loginRequest);


    @Operation(summary = "logout")
    @GetMapping("/both/logout")
    ResponseEntity<?> logout(Authentication authentication, HttpServletRequest request, HttpServletResponse response);
}

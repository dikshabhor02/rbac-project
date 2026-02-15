package com.example.rbac.controller;

import ch.qos.logback.core.net.SMTPAppenderBase;
import com.example.rbac.dto.LoginRequest;
import com.example.rbac.dto.JwtResponse;
import com.example.rbac.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(userDetails);






        return ResponseEntity.ok(new JwtResponse(token));
    }
}









//package com.example.rbac.controller;
//
//import com.example.rbac.entity.ERole;
//import com.example.rbac.entity.Role;
//import com.example.rbac.entity.User;
//import com.example.rbac.repository.RoleRepository;
//import com.example.rbac.repository.UserRepository;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashSet;
//import java.util.Set;
//
//@RestController
//@RequestMapping("/auth")
//@CrossOrigin(origins = "*")
//public class AuthController {
//
//    private final UserRepository userRepository;
//    private final RoleRepository roleRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    public AuthController(UserRepository userRepository,
//                          RoleRepository roleRepository,
//                          PasswordEncoder passwordEncoder) {
//        this.userRepository = userRepository;
//        this.roleRepository = roleRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
//
//        User user = new User();
//        user.setUsername(request.getUsername());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//
//        Set<com.example.rbac.entity.Role> roles = new HashSet<>();
//        for (String roleName : request.getRoles()) {
//            Role role = roleRepository.findByName(ERole.valueOf(roleName))
//                    .orElseThrow(() -> new RuntimeException("Role not found"));
//
//            roles.add((com.example.rbac.entity.Role) role);
//        }
//
//        user.setRoles(roles);
//        userRepository.save(user);
//
//        return ResponseEntity.ok("User registered successfully");
//    }
//}
//
//
//
//
//
//
//
//
//
////package com.example.rbac.controller;
////
////import com.example.rbac.model.Role;
////import com.example.rbac.model.User;
////import com.example.rbac.service.RoleService;
////import com.example.rbac.service.UserService;
////import org.springframework.security.crypto.password.PasswordEncoder;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.Set;
////
////@RestController
////@RequestMapping("/api/auth")
////public class AuthController {
////
////    private final UserService userService;
////    private final RoleService roleService;
////    private final PasswordEncoder passwordEncoder;
////
////    public AuthController(UserService userService,
////                          RoleService roleService,
////                          PasswordEncoder passwordEncoder) {
////        this.userService = userService;
////        this.roleService = roleService;
////        this.passwordEncoder = passwordEncoder;
////    }
////
////    @PostMapping("/signup")
////    public String signup(@RequestParam String username,
////                         @RequestParam String password,
////                         @RequestParam String role) {
////
////        if (userService.existsByUsername(username)) {
////            return "Username already exists";
////        }
////
////        Role userRole = roleService.findByName(role);
////
////        User user = new User();
////        user.setUsername(username);
////        user.setPassword(passwordEncoder.encode(password));
////        user.setRoles(Set.of(userRole));
////
////        userService.save(user);
////
////        return "User registered successfully";
////    }
////}

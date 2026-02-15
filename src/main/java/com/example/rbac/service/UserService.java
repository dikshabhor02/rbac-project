package com.example.rbac.service;

public interface UserService {
    void registerUser(String username, String password, String roleName);
}










//package com.example.rbac.service;
//
//import com.example.rbac.model.Role;
//import com.example.rbac.model.User;
//import com.example.rbac.repository.RoleRepository;
//import com.example.rbac.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.HashSet;
//import java.util.Set;
//
//@Service
//public class UserService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    public User registerUser(String username, String password) {
//
//        User user = new User();
//        user.setUsername(username);
//        user.setPassword(passwordEncoder.encode(password));
//
//        Role role = roleRepository.findByName("ROLE_USER")
//                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));
//
//        Set<Role> roles = new HashSet<>();
//        roles.add(role);
//        user.setRoles(roles);
//
//        return userRepository.save(user);
//    }
//}
//

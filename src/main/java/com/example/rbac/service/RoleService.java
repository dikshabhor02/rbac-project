package com.example.rbac.service;

import com.example.rbac.entity.ERole;
import com.example.rbac.entity.Role;

public interface RoleService {
    Role findByName(ERole roleName);
}











//package com.example.rbac.service;
//
//import com.example.rbac.model.Role;
//import com.example.rbac.repository.RoleRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class RoleService {
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    public Role createRole(String roleName) {
//        return roleRepository.save(new Role(roleName));
//    }
//}


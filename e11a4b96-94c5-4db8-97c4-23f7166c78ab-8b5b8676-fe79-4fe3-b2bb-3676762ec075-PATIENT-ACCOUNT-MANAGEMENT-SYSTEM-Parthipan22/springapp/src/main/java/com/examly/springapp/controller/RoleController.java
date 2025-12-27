package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    RoleService roleService;

    @PostMapping
    public ResponseEntity<Role> saveRole(@RequestBody Role role) {
        Role savedRole = roleService.saveRole(role);
        if (savedRole != null) {
            return new ResponseEntity<>(savedRole, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getRole() {
        List<Role> savedRoles = roleService.getRole();
        return new ResponseEntity<>(savedRoles, HttpStatus.OK);
    }

    @GetMapping("/{roleId}")
    public ResponseEntity<?> getRoleId(@PathVariable Long roleId) {
        Role savedRole = roleService.getRoleId(roleId);
        if (savedRole != null) {
            return new ResponseEntity<>(savedRole, HttpStatus.OK);
        }
        return new ResponseEntity<>("Role not found", HttpStatus.NOT_FOUND);
    }


    @PutMapping("/{roleId}")
    public ResponseEntity<Role> putRole(
            @RequestBody Role role,
            @PathVariable Long roleId) {

        Role updatedRole = roleService.putRole(role, roleId);
        if (updatedRole != null) {
            return new ResponseEntity<>(updatedRole, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{roleId}")
    public ResponseEntity<Boolean> deleteRole(@PathVariable Long roleId) {

        Boolean deleted = roleService.deleteRoleId(roleId);
        if (deleted) {
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<Role>> getAllRoles(
            @PathVariable int pageNo,
            @PathVariable int pageSize) {

        Page<Role> page = roleService.findAllPaged(pageNo, pageSize);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }

    @GetMapping("/page/{pageNo}/{pageSize}/{sortBy}")
    public ResponseEntity<Page<Role>> getAllRolesSorted(
            @PathVariable int pageNo,
            @PathVariable int pageSize,
            @PathVariable String sortBy) {

        Page<Role> page = roleService.findAllPagedBySort(pageNo, pageSize, sortBy);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }
}

   
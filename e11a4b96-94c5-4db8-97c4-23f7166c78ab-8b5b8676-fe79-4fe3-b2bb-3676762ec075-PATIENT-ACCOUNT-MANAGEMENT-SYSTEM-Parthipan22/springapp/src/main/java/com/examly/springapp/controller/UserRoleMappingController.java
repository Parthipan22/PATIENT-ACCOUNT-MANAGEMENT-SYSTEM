package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> saveUserRoleMapping(
            @RequestBody UserRoleMapping userRoleMapping) {

        UserRoleMapping savedURM =
                userRoleMappingService.saveUserRoleMapping(userRoleMapping);

        if (savedURM != null) {
            return new ResponseEntity<>(savedURM, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getUserRoleMappings() {

        List<UserRoleMapping> savedURM =
                userRoleMappingService.getUserRoleMapping();

        if (!savedURM.isEmpty()) {
            return new ResponseEntity<>(savedURM, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{userRoleMappingId}")
    public ResponseEntity<?> getUserRoleMappingByUserId(
            @PathVariable Long userRoleMappingId) {

        UserRoleMapping savedURM =
                userRoleMappingService.getUserRoleMappingByUserId(userRoleMappingId);

        if (savedURM != null) {
            return new ResponseEntity<>(savedURM, HttpStatus.OK);
        }
        return new ResponseEntity<>("User role mapping not found",
                HttpStatus.NOT_FOUND);
    }

    

    @PutMapping("/{userRoleMappingId}")
    public ResponseEntity<UserRoleMapping> putUserRoleMapping(
            @RequestBody UserRoleMapping userRoleMapping,
            @PathVariable Long userRoleMappingId) {

        UserRoleMapping savedURM =
                userRoleMappingService.putUserRoleMapping(
                        userRoleMapping, userRoleMappingId);

        if (savedURM != null) {
            return new ResponseEntity<>(savedURM, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{userRoleMappingId}")
    public ResponseEntity<Boolean> deleteUserRoleMappingId(
            @PathVariable Long userRoleMappingId) {

        Boolean deleted =
                userRoleMappingService.deleteUserRoleMappingId(userRoleMappingId);

        if (deleted) {
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
@GetMapping("/page/{pageNo}/{pageSize}")
public ResponseEntity<List<UserRoleMapping>> getPaginatedUserRoleMappings(
        @PathVariable int pageNo,
        @PathVariable int pageSize) {

    List<UserRoleMapping> page =
            userRoleMappingService.getPaginated(pageNo, pageSize);

    return new ResponseEntity<>(page, HttpStatus.OK);
}

    

    @GetMapping("/page/{pageNo}/{pageSize}/{sortBy}")
    public ResponseEntity<List<UserRoleMapping>> getAllUserRoleMappingsSorted(
            @PathVariable int pageNo,
            @PathVariable int pageSize,
            @PathVariable String sortBy) {

        List<UserRoleMapping> list =
                userRoleMappingService.findAllBySort(
                        pageNo, pageSize, sortBy);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getUserRoleMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> mappings = userRoleMappingService.getUserRoleMappingsByUserId(userId);
        if (!mappings.isEmpty()) {
            return new ResponseEntity<>(mappings, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(
            @PathVariable Long userId, @PathVariable Long roleId) {
        UserRoleMapping mapping = userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId, roleId);
        if (mapping != null) {
            return new ResponseEntity<>(mapping, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

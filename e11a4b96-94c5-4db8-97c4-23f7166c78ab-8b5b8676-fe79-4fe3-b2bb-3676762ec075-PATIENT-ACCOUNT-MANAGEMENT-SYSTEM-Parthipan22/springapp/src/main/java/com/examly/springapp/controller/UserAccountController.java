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

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.service.UserAccountService;

@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    @Autowired
    UserAccountService userAccountService;

    @PostMapping
    public ResponseEntity<UserAccount> saveUserAccount(
            @RequestBody UserAccount userAccount) {

        UserAccount savedUA =
                userAccountService.saveUserAccount(userAccount);

        if (savedUA != null) {
            return new ResponseEntity<>(savedUA, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<List<UserAccount>> getUserAccounts() {

        List<UserAccount> savedUA =
                userAccountService.getUserAccount();

        if (!savedUA.isEmpty()) {
            return new ResponseEntity<>(savedUA, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{userAccountId}")
    public ResponseEntity<?> getUserAccountId(
            @PathVariable Long userAccountId) {

        UserAccount savedUA =
                userAccountService.getUserAccountId(userAccountId);

        if (savedUA != null) {
            return new ResponseEntity<>(savedUA, HttpStatus.OK);
        }
        return new ResponseEntity<>("User account not found",
                HttpStatus.NOT_FOUND);
    }

    

    @PutMapping("/{userAccountId}")
    public ResponseEntity<UserAccount> putUserAccount(
            @RequestBody UserAccount userAccount,
            @PathVariable Long userAccountId) {

        UserAccount savedUA =
                userAccountService.putUserAccount(
                        userAccount, userAccountId);

        if (savedUA != null) {
            return new ResponseEntity<>(savedUA, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{userAccountId}")
    public ResponseEntity<Boolean> deleteUserAccount(@PathVariable Long userAccountId) {

        Boolean deleted =
                userAccountService.deleteUserAccountId(userAccountId);

        if (deleted) {
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<List<UserAccount>> getAllUserAccounts(
            @PathVariable int pageNo,
            @PathVariable int pageSize) {

        List<UserAccount> list =
                userAccountService.findAll(pageNo, pageSize);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/page/{pageNo}/{pageSize}/{sortBy}")
    public ResponseEntity<List<UserAccount>> getAllUserAccountsSorted(
            @PathVariable int pageNo,
            @PathVariable int pageSize,
            @PathVariable String sortBy) {

        List<UserAccount> list =
                userAccountService.findAllBysort(
                        pageNo, pageSize, sortBy);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}

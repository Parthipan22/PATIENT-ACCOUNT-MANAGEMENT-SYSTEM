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

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;

@RestController
@RequestMapping("api/accountStatusLog")
public class AccountStatusLogController {
    @Autowired
    AccountStatusLogService accountStatusLogService;
    @PostMapping
    public ResponseEntity<AccountStatusLog> saveAccountStatusLog(@RequestBody  AccountStatusLog accountStatusLog){
        AccountStatusLog savedASL=accountStatusLogService.saveAccountStatusLog(accountStatusLog);
        if(savedASL!=null){
            return new ResponseEntity<>(savedASL,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping
public ResponseEntity<List<AccountStatusLog>> getAccountStatusLogs() {
    List<AccountStatusLog> savedASL = accountStatusLogService.getAccountStatusLog();
    if (!savedASL.isEmpty()) {
        return new ResponseEntity<>(savedASL, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
}

@GetMapping("/{accountStatusLogId}")
public ResponseEntity<?> getAccountStatusLogId(@PathVariable Long accountStatusLogId) {
AccountStatusLog savedASL = accountStatusLogService.getAccountStatusLogId(accountStatusLogId);
    if (savedASL != null) {
        return new ResponseEntity<>(savedASL, HttpStatus.OK);
    }
    return new ResponseEntity<>("Account status log not found", HttpStatus.NOT_FOUND);
}

@PutMapping("/{accountStatusLogId}")
public ResponseEntity<AccountStatusLog> putAccountStatusLog(@RequestBody AccountStatusLog accountStatusLog,@PathVariable Long accountStatusLogId) {
    AccountStatusLog savedASL =accountStatusLogService.putAccountStatusLog(accountStatusLog, accountStatusLogId);
    if (savedASL != null) {
        return new ResponseEntity<>(savedASL, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
@DeleteMapping("/{accountStatusLogId}")
public ResponseEntity<Boolean> deleteAccountStatusLog( @PathVariable Long accountStatusLogId) {
    Boolean deleted = accountStatusLogService.deleteAccountStatusLog(accountStatusLogId);
    if (deleted) {
        return new ResponseEntity<>(true, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
@GetMapping("/page/{pageNo}/{pageSize}")
public ResponseEntity<List<AccountStatusLog>> getAllAccountStatusLogs(@PathVariable int pageNo,@PathVariable int pageSize) {
    List<AccountStatusLog> list = accountStatusLogService.findAll(pageNo, pageSize);
    if (list.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(list, HttpStatus.OK);
}
@GetMapping("/page/{pageNo}/{pageSize}/{sortBy}")
public ResponseEntity<List<AccountStatusLog>> getAllAccountStatusLogsSorted( @PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String sortBy) {
    List<AccountStatusLog> list =accountStatusLogService.findAllBySort(pageNo, pageSize, sortBy);
    if (list.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(list, HttpStatus.OK);
}   
}

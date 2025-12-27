package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;

@Service
public interface UserAccountService {
    public UserAccount saveUserAccount(UserAccount userAccount);
    public List<UserAccount> getUserAccount();
    public UserAccount getUserAccountId(long userAccountId);
    public UserAccount putUserAccount(UserAccount userAccountNewDetails,Long userAccountId);
    public Boolean deleteUserAccountId(Long userAccountId);
    public List<UserAccount> findAll(int pageNo,int pageSize);
    public List<UserAccount> findAllBysort(int pageNo,int pageSize,String sortBy);
} 

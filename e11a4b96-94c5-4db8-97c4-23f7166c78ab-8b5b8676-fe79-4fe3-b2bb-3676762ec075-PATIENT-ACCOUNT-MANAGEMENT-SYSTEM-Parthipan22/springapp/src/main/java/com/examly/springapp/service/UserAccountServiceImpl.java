package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService{
@Autowired
UserAccountRepo uRepo;
    @Override
    public UserAccount saveUserAccount(UserAccount userAccount) {
        return uRepo.save(userAccount);
        }

    @Override
    public List<UserAccount> getUserAccount() {
        return uRepo.findAll();
         }

    @Override
    public UserAccount getUserAccountId(long userAccountId) {
        return uRepo.findById(userAccountId).orElse(null);
        }

    @Override
    public UserAccount putUserAccount(UserAccount userAccountNewDetails, Long userAccountId) {
        if(!uRepo.existsById(userAccountId)){
            return null;
        }
        UserAccount u=uRepo.findById(userAccountId).orElse(null);
        if(u!=null){
            u.setUsername(userAccountNewDetails.getUsername());
            u.setEmail(userAccountNewDetails.getEmail());
            u.setPasswordHash(userAccountNewDetails.getPasswordHash());
            u.setPhone(userAccountNewDetails.getPhone());
            u.setStatus(userAccountNewDetails.getStatus());
            return uRepo.save(u);
        }
        return null;
         }

    @Override
    public List<UserAccount> findAll(int pageNo, int pageSize) {
        Pageable pageable=PageRequest.of(pageNo, pageSize);
        return uRepo.findAll(pageable).getContent();
        }

    @Override
    public List<UserAccount> findAllBysort(int pageNo, int pageSize, String sortBy) {
        Sort sort=Sort.by(sortBy);
        Pageable pageable=PageRequest.of(pageNo,pageSize,sort);
        return uRepo.findAll(pageable).getContent();
        }

    @Override
    public Boolean deleteUserAccountId(Long userAccountId) {
        if(!uRepo.existsById(userAccountId)){
            return false;
        }
        uRepo.deleteById(userAccountId);
        return true;
        }
    
}

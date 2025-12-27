package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {
    @Autowired
        AccountStatusLogRepo asRepo;

    @Override
    public AccountStatusLog saveAccountStatusLog(AccountStatusLog accountStatusLog) {
    return asRepo.save(accountStatusLog);
    }

    @Override
    public List<AccountStatusLog> getAccountStatusLog() {
        return asRepo.findAll();
    }

    @Override
    public AccountStatusLog getAccountStatusLogId(Long accountStatusLogId) {
        return asRepo.findById(accountStatusLogId).orElse(null);
    }

    @Override
    public AccountStatusLog putAccountStatusLog(AccountStatusLog accountStatusLogNewDetails, Long accountStatusLogId) {
        if(!asRepo.existsById(accountStatusLogId)){
            return null;
        }
        AccountStatusLog asl=asRepo.findById(accountStatusLogId).orElse(null);
        if(asl!=null){
            asl.setChangedAt(accountStatusLogNewDetails.getChangedAt());
            asl.setChangedBy(accountStatusLogNewDetails.getChangedBy());
            asl.setUser(accountStatusLogNewDetails.getUser());
            asl.setOldStatus(accountStatusLogNewDetails.getOldStatus());
            asl.setNewStatus(accountStatusLogNewDetails.getNewStatus());
            return asRepo.save(asl);
        }
        return null;
        }

    @Override
    public boolean deleteAccountStatusLog(Long accountStatusLogId) {
        if(!asRepo.existsById(accountStatusLogId)){
            return false;
        }
        asRepo.deleteById(accountStatusLogId);
        return true;

    }

    @Override
    public List<AccountStatusLog> findAll(int pageNo, int pageSize) {
        Pageable pageable=PageRequest.of(pageNo, pageSize);
        return asRepo.findAll(pageable).getContent();
    }

    @Override
    public List<AccountStatusLog> findAllBySort(int pageNo, int pageSize, String sortBy) {
        Sort sort=Sort.by(sortBy);
        Pageable pageable=PageRequest.of(pageNo,pageSize,sort);
        return asRepo.findAll(pageable).getContent();
    }
}


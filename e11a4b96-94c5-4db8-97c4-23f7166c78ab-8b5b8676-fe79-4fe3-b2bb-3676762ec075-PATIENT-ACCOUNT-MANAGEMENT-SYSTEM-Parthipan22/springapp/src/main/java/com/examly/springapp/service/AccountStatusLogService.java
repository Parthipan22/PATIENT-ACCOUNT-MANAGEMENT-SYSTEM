package com.examly.springapp.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;

@Service
public interface AccountStatusLogService {
    public AccountStatusLog saveAccountStatusLog(AccountStatusLog accountStatusLog);
    public List<AccountStatusLog> getAccountStatusLog();
    public AccountStatusLog getAccountStatusLogId(Long accountStatusLogId);
    public AccountStatusLog putAccountStatusLog(AccountStatusLog accountStatusLogNewDetails,Long accountStatusLogId);
    public boolean deleteAccountStatusLog(Long accountStatusLogId);
    public List<AccountStatusLog> findAll(int pageNo,int pageSize);
    public List<AccountStatusLog> findAllBySort(int pageNo,int pageSize,String sortBy);
}
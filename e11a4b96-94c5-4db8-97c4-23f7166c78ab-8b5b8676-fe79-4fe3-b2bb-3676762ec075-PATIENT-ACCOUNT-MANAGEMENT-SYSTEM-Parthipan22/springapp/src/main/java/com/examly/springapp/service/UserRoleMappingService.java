package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;

@Service
public interface UserRoleMappingService {
    public UserRoleMapping saveUserRoleMapping(UserRoleMapping userRoleMapping);

public List<UserRoleMapping> getUserRoleMapping();
public UserRoleMapping getUserRoleMappingByUserId(long userRoleMappingId);
public UserRoleMapping putUserRoleMapping(UserRoleMapping userRoleMappingNewDetails,Long userRoleMappingId);
public Boolean deleteUserRoleMappingId(long userRoleMappingId);
public List<UserRoleMapping> getPaginated(int pageNo, int pageSize);
public List<UserRoleMapping> findAllBySort(int pageNo,int pageSize,String sortBy);
public List<UserRoleMapping> getUserRoleMappingsByUserId(Long userId);
public UserRoleMapping getUserRoleMappingByUserIdAndRoleId(Long userId, Long roleId);


    
} 

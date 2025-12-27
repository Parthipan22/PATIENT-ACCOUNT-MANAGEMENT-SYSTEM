package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    UserRoleMappingRepo urRepo;

    @Override
    public UserRoleMapping saveUserRoleMapping(UserRoleMapping userRoleMapping) {
        return urRepo.save(userRoleMapping);
    }

    @Override
    public List<UserRoleMapping> getUserRoleMapping() {
        return urRepo.findAll();
    }

    @Override
    public UserRoleMapping getUserRoleMappingByUserId(long userRoleMappingId) {
        return urRepo.findById(userRoleMappingId).orElse(null);
    }

    @Override
    public UserRoleMapping putUserRoleMapping(UserRoleMapping userRoleMappingNewDetails,Long userRoleMappingId) {
            if (!urRepo.existsById(userRoleMappingId)) {
            return null;
        }
        UserRoleMapping ur = urRepo.findById(userRoleMappingId).orElse(null);
        if (ur != null) {     
            ur.setUser(userRoleMappingNewDetails.getUser());
            ur.setRole(userRoleMappingNewDetails.getRole());
            return urRepo.save(ur);
        }
        return null;
    }

    @Override
    public List<UserRoleMapping> getPaginated(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        return urRepo.findAll(pageable).getContent();
    }

    @Override
    public List<UserRoleMapping> findAllBySort(int pageNo, int pageSize, String sortBy) {
        Sort sort = Sort.by(sortBy);
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        return urRepo.findAll(pageable).getContent();
    }

    @Override
    public Boolean deleteUserRoleMappingId(long userRoleMappingId) {
       if(!urRepo.existsById(userRoleMappingId)){
        return false;
       }
      urRepo.deleteById(userRoleMappingId);
      return true; 
    }

    @Override
    public List<UserRoleMapping> getUserRoleMappingsByUserId(Long userId) {
        return urRepo.findByUserId(userId);
    }

    @Override
    public UserRoleMapping getUserRoleMappingByUserIdAndRoleId(Long userId, Long roleId) {
        return urRepo.findByUserIdAndRoleId(userId, roleId);
    }
}

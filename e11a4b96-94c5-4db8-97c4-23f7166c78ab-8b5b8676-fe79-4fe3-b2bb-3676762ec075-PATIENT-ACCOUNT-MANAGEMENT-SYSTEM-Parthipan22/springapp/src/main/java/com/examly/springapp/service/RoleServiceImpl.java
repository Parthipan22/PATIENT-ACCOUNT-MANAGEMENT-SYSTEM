package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    RoleRepo rRepo;

    @Override
    public Role saveRole(Role role) {
        return rRepo.save(role);
         }

    @Override
    public List<Role> getRole() {
        return rRepo.findAll();
           }

    @Override
    public Role getRoleId(Long roleId) {
        return rRepo.findById(roleId).orElse(null);
        }

    @Override
    public Role putRole(Role rolenewDetails, Long roleId) {
        if(!rRepo.existsById(roleId)){
            return null;
        }
        Role r=rRepo.findById(roleId).orElse(null);
        if(r!=null){
        r.setRoleName(rolenewDetails.getRoleName());
        return rRepo.save(r);
         }
         return null;
        }

    @Override
    public Boolean deleteRoleId(Long roleId) {
        if(rRepo.existsById(roleId)){
            return false;
        }
        rRepo.deleteById(roleId);
        return true;
        }

    @Override
    public List<Role> findAll(int pageNo, int pageSize) {
        Pageable pageable=PageRequest.of(pageNo, pageSize);
        return rRepo.findAll(pageable).getContent();
        }

    @Override
    public List<Role> findAllBySort(int pageNo, int pageSize, String sortBy) {
        Sort sort=Sort.by(sortBy);
        Pageable pageable=PageRequest.of(pageNo,pageSize,sort);
        return rRepo.findAll(pageable).getContent();
      }
    @Override
    public Page<Role> findAllPaged(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        return rRepo.findAll(pageable);
    }

    @Override
    public Page<Role> findAllPagedBySort(int pageNo, int pageSize, String sortBy) {
        Sort sort = Sort.by(sortBy);
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        return rRepo.findAll(pageable);
    }
    
}

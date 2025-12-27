package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;

@Service
public interface RoleService {
 
 public Role saveRole(Role role);
 public List<Role> getRole();
 public Role getRoleId(Long roleId);
 public Role putRole(Role rolenewDetails,Long roleId);
 public Boolean deleteRoleId(Long roleId);
 public List<Role> findAll(int pageNo,int pageSize);
 public List<Role> findAllBySort(int pageNo,int pageSize,String sortBy);
 public Page<Role> findAllPaged(int pageNo, int pageSize);
 public Page<Role> findAllPagedBySort(int pageNo, int pageSize, String sortBy);
}

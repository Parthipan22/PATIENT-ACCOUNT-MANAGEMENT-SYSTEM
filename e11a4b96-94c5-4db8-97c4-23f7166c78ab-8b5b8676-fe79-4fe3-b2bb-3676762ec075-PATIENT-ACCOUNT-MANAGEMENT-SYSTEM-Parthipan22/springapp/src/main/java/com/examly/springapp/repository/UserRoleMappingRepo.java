package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.UserRoleMapping;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping,Long>{
    List<UserRoleMapping> findByUserId(Long userId);
    UserRoleMapping findByUserIdAndRoleId(Long userId, Long roleId);
}

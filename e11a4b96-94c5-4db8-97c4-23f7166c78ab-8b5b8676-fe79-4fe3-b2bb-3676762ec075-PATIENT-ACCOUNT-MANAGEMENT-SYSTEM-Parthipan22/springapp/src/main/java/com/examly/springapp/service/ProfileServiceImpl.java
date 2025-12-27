package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
@Service
public class ProfileServiceImpl implements ProfileService {
    @Autowired
    ProfileRepo pRepo;

    @Override
    public Profile saveProfile(Profile profile) {
        return pRepo.save(profile);
}

    @Override
    public List<Profile> getProfile() {
        return pRepo.findAll();
          }

    @Override
    public Profile getProfileId(Long profileId) {
        return pRepo.findById(profileId).orElse(null);
       }

    @Override
    public Profile putProfile(Profile profileNewDetails, Long profileId) {
        if(!pRepo.existsById(profileId)){
            return null;
        }
        Profile p=pRepo.findById(profileId).orElse(null);
        if(p!=null){
            p.setLastName(profileNewDetails.getLastName());
            p.setFirstName(profileNewDetails.getFirstName());
            p.setAddress(profileNewDetails.getAddress());
            p.setDob(profileNewDetails.getDob());
            p.setGender(profileNewDetails.getGender());
            return pRepo.save(p);
        }
        return null;
        }


    @Override
    public boolean deleteProfile(Long profileId) {
        if(!pRepo.existsById(profileId)){
            return false;
        }
        pRepo.deleteById(profileId);
        return true;
      }

    @Override
    public List<Profile> findAll(int pageNo, int pageSize) {
        Pageable pageable=PageRequest.of(pageNo,pageSize);
        return pRepo.findAll(pageable).getContent();
          }

    @Override
    public List<Profile> findAllBySort(int pageNo, int pageSize, String sortBy) {
        Sort sort=Sort.by(sortBy);
        Pageable pageable=PageRequest.of(pageNo,pageSize,sort);
        return pRepo.findAll(pageable).getContent();
         }

    @Override
    public List<Profile> getProfileByName(String firstName) {
        return pRepo.findByFirstName(firstName);
    }

    @Override
    public List<Profile> getProfilesByNameAndAddress(String firstName, String address) {
        return pRepo.findByFirstNameAndAddress(firstName, address);
    }
    
        }

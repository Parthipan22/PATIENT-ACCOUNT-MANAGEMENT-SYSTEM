package com.examly.springapp.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;

@Service
public interface ProfileService {
    public Profile saveProfile(Profile profile);
    public List<Profile> getProfile();
    public Profile getProfileId(Long profileId);
    public Profile putProfile(Profile profileNewDetails,Long profileId);
    public boolean deleteProfile(Long profileId);
    public List<Profile> findAll(int pageNo,int pageSize);
    public List<Profile> findAllBySort(int pageNo,int pageSize,String sortBy);
    public List<Profile> getProfileByName(String firstName);
    public List<Profile> getProfilesByNameAndAddress(String firstName, String address);
}
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    ProfileService profileService;

    @PostMapping
    public ResponseEntity<Profile> saveProfile(@RequestBody Profile profile) {
        Profile savedProfile = profileService.saveProfile(profile);
        if (savedProfile != null) {
            return new ResponseEntity<>(savedProfile, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getProfile() {
        List<Profile> savedProfiles = profileService.getProfile();
        if (!savedProfiles.isEmpty()) {
            return new ResponseEntity<>(savedProfiles, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{profileId}")
    public ResponseEntity<?> getProfileId(@PathVariable Long profileId) {
        Profile savedProfile = profileService.getProfileId(profileId);
        if (savedProfile != null) {
            return new ResponseEntity<>(savedProfile, HttpStatus.OK);
        }
        return new ResponseEntity<>("Profile not found", HttpStatus.NOT_FOUND);
    }

   

    @PutMapping("/{profileId}")
    public ResponseEntity<Profile> putProfile( @RequestBody Profile profileNewDetails,@PathVariable Long profileId) {
        Profile updatedProfile =profileService.putProfile(profileNewDetails,profileId);

        if (updatedProfile != null) {
            return new ResponseEntity<>(updatedProfile, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{profileId}")
    public ResponseEntity<Boolean> deleteProfile(@PathVariable Long profileId) {

        Boolean deleted = profileService.deleteProfile(profileId);
        if (deleted) {
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<List<Profile>> getAllProfiles(
            @PathVariable int pageNo,
            @PathVariable int pageSize) {

        List<Profile> list = profileService.findAll(pageNo, pageSize);
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @GetMapping("/page/{pageNo}/{pageSize}/{sortBy}")
    public ResponseEntity<List<Profile>> getAllProfilesSorted(
            @PathVariable int pageNo,
            @PathVariable int pageSize,
            @PathVariable String sortBy) {

        List<Profile> list =
                profileService.findAllBySort(pageNo, pageSize, sortBy);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/name/{firstName}")
    public ResponseEntity<List<Profile>> getProfileByName(@PathVariable String firstName) {
        List<Profile> profiles = profileService.getProfileByName(firstName);
        if (!profiles.isEmpty()) {
            return new ResponseEntity<>(profiles, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search/{firstName}/{address}")
    public ResponseEntity<List<Profile>> getProfilesByNameAndAddress(
            @PathVariable String firstName, @PathVariable String address) {
        List<Profile> profiles = profileService.getProfilesByNameAndAddress(firstName, address);
        if (!profiles.isEmpty()) {
            return new ResponseEntity<>(profiles, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

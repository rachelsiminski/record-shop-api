package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController {
    private ProfileService profileService;
    private UserService userService;

    public ProfileController(ProfileService profileService, UserService userService)
    {
        this.profileService = profileService;
        this.userService = userService;
    }

    private int getUserId(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());
        return user.getId();
    }

    @GetMapping
    public Profile getProfile(Principal principal)
    {
        Profile profile = profileService.getByUserId(getUserId(principal));
        if (profile == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return profile;
    }
    @PutMapping
    public Profile updateProfile(@RequestBody Profile profile, Principal principal)
    {
        Profile updated = profileService.update(getUserId(principal), profile);

        if (updated == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return updated;
    }
}

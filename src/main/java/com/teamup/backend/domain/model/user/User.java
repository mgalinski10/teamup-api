package com.teamup.backend.domain.model.user;

import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;

public class User {
    private UserId id;
    private Email email;
    private String password;
    private FirstName firstName;
    private LastName lastName;
    private Gender gender;
    private Bio bio;
    private Address address;
    private String avatarUrl;
    private UserRole role;

    public User(
            UserId id,
            Email email,
            String password,
            FirstName firstName,
            LastName lastName,
            Gender gender,
            Bio bio,
            Address address,
            String avatarUrl,
            UserRole role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.bio = bio;
        this.address = address;
        this.avatarUrl = avatarUrl;
        this.role = role;
    }

    public void changeProfileDetails(FirstName newFirstName, LastName newLastName, Bio newBio) {
        this.firstName = newFirstName;
        this.lastName = newLastName;
        this.bio = newBio;
    }

    public void changeEmail(Email newEmail) {
        this.email = newEmail;
    }

    public void changeAddress(Address newAddress) {
        this.address = newAddress;
    }

    public void changeAvatar(String newAvatarUrl) {
        this.avatarUrl = newAvatarUrl;
    }

    public UserId getId() {
        return id;
    }

    public Email getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public FirstName getFirstName() {
        return firstName;
    }

    public LastName getLastName() {
        return lastName;
    }

    public Bio getBio() {
        return bio;
    }

    public Gender getGender() {
        return gender;
    }

    public Address getAddress() {
        return address;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public UserRole getRole() {
        return role;
    }
}

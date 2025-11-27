package com.jhf.dto;

import com.jhf.models.Post;
import com.jhf.models.UserGroupRelation;
import com.jhf.models.UserRelationship;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

public class UserDetailedDTO {
    private String username;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String bio;
    private String password;

    private Set<PostDTO> posts = new LinkedHashSet<>();

//    private Set<UserGroupRelation> userGroupRelations = new LinkedHashSet<>();

    private Set<UserRelationshipDTO> userRelationships = new LinkedHashSet<>();

    public UserDetailedDTO(String username, String email, String phone, String firstName, String lastName, LocalDate dateOfBirth, String gender, String bio, String password, Set<PostDTO> posts, Set<UserRelationshipDTO> userRelationships) {
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.bio = bio;
        this.password = password;
        this.posts = posts;
        this.userRelationships = userRelationships;
    }

    // Getters and setters (or use Lombok annotations like @Getter and @Setter)


    public Set<PostDTO> getPosts() {
        return posts;
    }

    public void setPosts(Set<PostDTO> posts) {
        this.posts = posts;
    }

    public Set<UserRelationshipDTO> getUserRelationships() {
        return userRelationships;
    }

    public void setUserRelationships(Set<UserRelationshipDTO> userRelationships) {
        this.userRelationships = userRelationships;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}

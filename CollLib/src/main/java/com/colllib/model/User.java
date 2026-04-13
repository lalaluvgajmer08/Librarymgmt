package com.colllib.model;

import java.io.Serializable;
import java.util.Date;

/**
 * User entity representing both admin and regular users.
 * Maps to the 'users' table in the database.
 */
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private int userId;
    private String fullName;
    private String email;
    private String phone;
    private String passwordHash;
    private String passwordSalt;
    private Date dateOfBirth;
    private String address;
    private String profileImage;
    private Role role;
    private Status status;
    private Date createdAt;
    private Date updatedAt;

    // Associated academic info (lazy-loaded)
    private AcademicInfo academicInfo;

    /** User roles */
    public enum Role {
        ADMIN, USER
    }

    /** Account approval status */
    public enum Status {
        PENDING, APPROVED, REJECTED
    }

    // ─── Constructors ────────────────────────────────────────

    public User() {
        this.role = Role.USER;
        this.status = Status.PENDING;
        this.profileImage = "default-avatar.png";
    }

    public User(String fullName, String email, String phone, String passwordHash, String passwordSalt) {
        this();
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
        this.passwordSalt = passwordSalt;
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getPasswordSalt() { return passwordSalt; }
    public void setPasswordSalt(String passwordSalt) { this.passwordSalt = passwordSalt; }

    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    public AcademicInfo getAcademicInfo() { return academicInfo; }
    public void setAcademicInfo(AcademicInfo academicInfo) { this.academicInfo = academicInfo; }

    // ─── Utility Methods ─────────────────────────────────────

    public boolean isAdmin() {
        return this.role == Role.ADMIN;
    }

    public boolean isApproved() {
        return this.status == Status.APPROVED;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", status=" + status +
                '}';
    }
}

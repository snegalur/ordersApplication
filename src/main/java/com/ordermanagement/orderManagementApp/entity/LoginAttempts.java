package com.ordermanagement.orderManagementApp.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "login_attempts")
public class LoginAttempts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private Boolean isSuccessfulLogin;
    private LocalDateTime lastSuccessfulLoginDate;
    private Integer counter;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Boolean getSuccessfulLogin() {
        return isSuccessfulLogin;
    }

    public void setSuccessfulLogin(Boolean successfulLogin) {
        isSuccessfulLogin = successfulLogin;
    }

    public LocalDateTime getLastSuccessfulLoginDate() {
        return lastSuccessfulLoginDate;
    }

    public void setLastSuccessfulLoginDate(LocalDateTime lastSuccessfulLoginDate) {
        this.lastSuccessfulLoginDate = lastSuccessfulLoginDate;
    }

    public Integer getCounter() {
        return counter;
    }

    public void setCounter(Integer counter) {
        this.counter = counter;
    }
}

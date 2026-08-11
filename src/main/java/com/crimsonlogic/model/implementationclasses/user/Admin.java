package com.crimsonlogic.model.implementationclasses.user;

import com.crimsonlogic.model.abstractclasses.User;

import java.time.LocalDate;


public class Admin extends User {
    private LocalDate joiningDate;

    public Admin(String userId, String userName, String userEmail, String userPhNo, String password, LocalDate joiningDate) {
        super(userId, userName, userEmail, userPhNo, password);
        this.joiningDate = joiningDate;
    }

    public Admin(){

    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return "Admin{" +
                super.toString() +
                '}';
    }
}

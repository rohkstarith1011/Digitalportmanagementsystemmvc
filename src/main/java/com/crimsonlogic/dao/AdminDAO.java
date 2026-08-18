package com.crimsonlogic.dao;

import com.crimsonlogic.model.implementationclasses.user.Admin;

import java.util.List;

import org.apache.ibatis.annotations.Insert;

public interface AdminDAO {

		
        int updateAdmin(Admin admin);

        Admin getAdminById(String adminId);

        Admin getAdminByName(String adminName);
        
        List<Admin> getAllAdmins();

        Admin authenticate(Admin admin);
}

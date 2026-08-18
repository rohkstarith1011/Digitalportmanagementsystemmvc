package com.crimsonlogic.dao;

import java.util.List;

import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;

public interface CustomsOfficerDAO {

    int addCustomsOfficer(CustomsOfficer customsOfficer);

    int updateCustomsOfficer(CustomsOfficer customsOfficer);

    int deleteCustomsOfficer(String customsOfficerId);

    CustomsOfficer getCustomsOfficerById(String customsOfficerId);

    CustomsOfficer getCustomsOfficerByName(String customsOfficerName);

    List<CustomsOfficer> getAllCustomsOfficers();

    CustomsOfficer authenticate(CustomsOfficer customsOfficer);
    
    CustomsOfficer getCustomsOfficerByEmail(String email);

}
package com.crimsonlogic.dao;

import com.crimsonlogic.model.implementationclasses.user.YardOperator;

import java.util.List;

public interface YardOperatorDAO {

    int addYardOperator(YardOperator yardOperator);

    int updateYardOperator(YardOperator yardOperator);

    int deleteYardOperator(String yardOperatorId);

    YardOperator getYardOperatorById(String yardOperatorId);

    YardOperator getYardOperatorByName(String yardOperatorName);

    List<YardOperator> getAllYardOperators();

    YardOperator authenticate(YardOperator yardOperator);

    YardOperator getYardOperatorByEmail(String userEmail);
    
    
}
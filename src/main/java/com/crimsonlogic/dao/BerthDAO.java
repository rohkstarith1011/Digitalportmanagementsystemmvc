package com.crimsonlogic.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.crimsonlogic.model.implementationclasses.portfacility.Berth;

public interface BerthDAO {

    int addBerth(Berth berth);

    int updateBerth(Berth berth);

    int deleteBerth(String berthId);

    Berth getBerthById(String berthId);

    Berth getBerthByName(String berthName);

    List<Berth> getAllBerths();

    /*
     * Business Methods
     */

    int occupyBerth(String berthId);

    int releaseBerth(String berthId);

    List<Berth> getAvailableBerthsByPort(
            @Param("portId") String portId
    );

}
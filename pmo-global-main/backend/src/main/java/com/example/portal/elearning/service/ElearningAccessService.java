package com.example.portal.elearning.service;

import com.example.portal.elearning.ElearningCourse;

public interface ElearningAccessService {

    boolean userHasCourseAccess(String userId, ElearningCourse course);

    boolean userHasCertificationAccess(String userId, String certificationId);

    void assertUserHasCourseAccess(String userId, ElearningCourse course);
}

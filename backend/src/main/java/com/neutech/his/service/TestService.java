package com.neutech.his.service;

import com.neutech.his.entity.Test;
import java.util.List;

public interface TestService {
    
    Test addTest(Test test);
    
    Test updateTest(Test test);
    
    boolean deleteTest(Long id);
    
    Test getTestById(Long id);
    
    List<Test> getTestsByPatientId(Long patientId);
    
    List<Test> getTestsByRecordId(Long recordId);
}
package com.neutech.his.service.impl;

import com.neutech.his.entity.Test;
import com.neutech.his.mapper.TestMapper;
import com.neutech.his.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class TestServiceImpl implements TestService {

    @Autowired
    private TestMapper testMapper;

    @Override
    @Transactional
    public Test addTest(Test test) {
        if (test.getTestNo() == null || test.getTestNo().isEmpty()) {
            String testNo = "TEST" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            test.setTestNo(testNo);
        }
        if (test.getStatus() == null) {
            test.setStatus(1);
        }
        test.setCreateTime(LocalDateTime.now());
        test.setUpdateTime(LocalDateTime.now());
        testMapper.insert(test);
        return testMapper.selectById(test.getId());
    }

    @Override
    @Transactional
    public Test updateTest(Test test) {
        test.setUpdateTime(LocalDateTime.now());
        testMapper.update(test);
        return testMapper.selectById(test.getId());
    }

    @Override
    @Transactional
    public boolean deleteTest(Long id) {
        return testMapper.deleteById(id) > 0;
    }

    @Override
    public Test getTestById(Long id) {
        return testMapper.selectById(id);
    }

    @Override
    public List<Test> getTestsByPatientId(Long patientId) {
        return testMapper.selectByPatientId(patientId);
    }

    @Override
    public List<Test> getTestsByRecordId(Long recordId) {
        return testMapper.selectByRecordId(recordId);
    }
}
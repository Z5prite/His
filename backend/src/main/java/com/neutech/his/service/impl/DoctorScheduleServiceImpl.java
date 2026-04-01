package com.neutech.his.service.impl;

import com.neutech.his.entity.DoctorSchedule;
import com.neutech.his.mapper.DoctorScheduleMapper;
import com.neutech.his.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorScheduleServiceImpl implements DoctorScheduleService {

    @Autowired
    private DoctorScheduleMapper doctorScheduleMapper;

    @Override
    @Transactional
    public DoctorSchedule addSchedule(DoctorSchedule doctorSchedule) {
        if (doctorSchedule.getMaxPatients() == null) {
            doctorSchedule.setMaxPatients(50);
        }
        if (doctorSchedule.getCurrentPatients() == null) {
            doctorSchedule.setCurrentPatients(0);
        }
        if (doctorSchedule.getStatus() == null) {
            doctorSchedule.setStatus(1);
        }
        doctorSchedule.setCreateTime(LocalDateTime.now());
        doctorScheduleMapper.insert(doctorSchedule);
        return doctorScheduleMapper.selectById(doctorSchedule.getId());
    }

    @Override
    @Transactional
    public DoctorSchedule updateSchedule(DoctorSchedule doctorSchedule) {
        doctorScheduleMapper.update(doctorSchedule);
        return doctorScheduleMapper.selectById(doctorSchedule.getId());
    }

    @Override
    @Transactional
    public boolean deleteSchedule(Long id) {
        return doctorScheduleMapper.deleteById(id) > 0;
    }

    @Override
    public DoctorSchedule getScheduleById(Long id) {
        return doctorScheduleMapper.selectById(id);
    }

    @Override
    public List<DoctorSchedule> getSchedulesByDoctorId(Long doctorId) {
        return doctorScheduleMapper.selectByDoctorId(doctorId);
    }

    @Override
    public List<DoctorSchedule> getSchedulesByDate(String scheduleDate) {
        return doctorScheduleMapper.selectByDate(scheduleDate);
    }

    @Override
    public List<DoctorSchedule> getAllSchedules() {
        return doctorScheduleMapper.selectAll();
    }
}
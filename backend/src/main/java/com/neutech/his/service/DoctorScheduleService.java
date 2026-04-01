package com.neutech.his.service;

import com.neutech.his.entity.DoctorSchedule;
import java.util.List;

public interface DoctorScheduleService {

    DoctorSchedule addSchedule(DoctorSchedule doctorSchedule);

    DoctorSchedule updateSchedule(DoctorSchedule doctorSchedule);

    boolean deleteSchedule(Long id);

    DoctorSchedule getScheduleById(Long id);

    List<DoctorSchedule> getSchedulesByDoctorId(Long doctorId);

    List<DoctorSchedule> getSchedulesByDate(String scheduleDate);

    List<DoctorSchedule> getAllSchedules();
}
package com.neutech.his.mapper;

import com.neutech.his.entity.DoctorSchedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DoctorScheduleMapper {

    int insert(DoctorSchedule doctorSchedule);

    int update(DoctorSchedule doctorSchedule);

    int deleteById(Long id);

    DoctorSchedule selectById(Long id);

    List<DoctorSchedule> selectByDoctorId(Long doctorId);

    List<DoctorSchedule> selectByDate(@Param("scheduleDate") String scheduleDate);

    List<DoctorSchedule> selectAll();
}
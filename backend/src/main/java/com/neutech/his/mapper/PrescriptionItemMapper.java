package com.neutech.his.mapper;

import com.neutech.his.entity.PrescriptionItem;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PrescriptionItemMapper {
    
    int insert(PrescriptionItem prescriptionItem);
    
    int deleteById(Long id);
    
    List<PrescriptionItem> selectByPrescriptionId(Long prescriptionId);
}
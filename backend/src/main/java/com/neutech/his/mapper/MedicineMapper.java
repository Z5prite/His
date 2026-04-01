package com.neutech.his.mapper;

import com.neutech.his.entity.Medicine;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface MedicineMapper {
    
    int insert(Medicine medicine);
    
    int update(Medicine medicine);
    
    int deleteById(Long id);
    
    Medicine selectById(Long id);
    
    List<Medicine> selectAll();
    
    int updateStock(@Param("id") Long id, @Param("quantity") Integer quantity);
}
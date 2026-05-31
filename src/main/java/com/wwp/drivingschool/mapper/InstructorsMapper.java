package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.Instructors;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wwp.drivingschool.pojo.dto.InstructorDTO;
import com.wwp.drivingschool.pojo.vo.InstructorRankingVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author Administrator
* @description 针对表【instructors(教练信息表（教练简历）)】的数据库操作Mapper
* @createDate 2025-04-16 16:42:08
* @Entity com.wwp.drivingschool.pojo.Instructors
*/
@Mapper
public interface InstructorsMapper extends BaseMapper<Instructors> {

    @Select( "SELECT * FROM instructors WHERE instructor_id = #{instructorId}")
    Instructors findById(@Param("instructorId") String instructorId);

    List<InstructorRankingVO> getInstructorRankings();
}





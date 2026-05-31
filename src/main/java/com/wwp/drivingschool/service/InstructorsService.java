package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.Instructors;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.InstructorDTO;
import com.wwp.drivingschool.pojo.vo.InstructorRankingVO;

import java.util.List;

/**
* @author Administrator
* @description 针对表【instructors(教练信息表（教练简历）)】的数据库操作Service
* @createDate 2025-04-16 16:42:08
*/
public interface InstructorsService extends IService<Instructors> {

    int addInstructor(InstructorDTO dto);

    int updateInstructor(InstructorDTO dto);

    int deleteInstructor(String instructorId);

    Page<Instructors> getInstructorsPage(int pageNum, int pageSize, String name, String phoneNumber,String licenseType);

    List<InstructorRankingVO> getInstructorRankings();
}

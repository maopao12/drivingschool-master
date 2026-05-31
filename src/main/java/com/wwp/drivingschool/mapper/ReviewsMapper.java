package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.Reviews;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wwp.drivingschool.pojo.vo.ReviewVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【reviews(学员对教练的评论表)】的数据库操作Mapper
* @createDate 2025-06-03 10:07:48
* @Entity com.wwp.drivingschool.pojo.Reviews
*/
@Mapper
public interface ReviewsMapper extends BaseMapper<Reviews> {

    void save(@Param("review") Reviews review);

    List<ReviewVO> selectByInstructorId(@Param("instructorId") String instructorId);

    List<ReviewVO> getReviewsByInstructorId(String instructorId);
}





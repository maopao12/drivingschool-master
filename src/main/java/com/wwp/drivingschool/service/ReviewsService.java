package com.wwp.drivingschool.service;

import com.wwp.drivingschool.pojo.Reviews;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.ReviewDTO;
import com.wwp.drivingschool.pojo.vo.ReviewVO;

import java.util.List;

/**
* @author Administrator
* @description 针对表【reviews(学员对教练的评论表)】的数据库操作Service
* @createDate 2025-06-03 10:07:48
*/
public interface ReviewsService extends IService<Reviews> {

    void addReview(ReviewDTO reviewDTO);

    List<ReviewVO> getReviewsByInstructorId(String instructorId);
}

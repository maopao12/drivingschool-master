package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.mapper.InstructorsMapper;
import com.wwp.drivingschool.mapper.UsersMapper;
import com.wwp.drivingschool.pojo.Instructors;
import com.wwp.drivingschool.pojo.Reviews;
import com.wwp.drivingschool.pojo.Users;
import com.wwp.drivingschool.pojo.dto.ReviewDTO;
import com.wwp.drivingschool.pojo.vo.ReviewVO;
import com.wwp.drivingschool.service.ReviewsService;
import com.wwp.drivingschool.mapper.ReviewsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
* @author Administrator
* @description 针对表【reviews(学员对教练的评论表)】的数据库操作Service实现
* @createDate 2025-06-03 10:07:48
*/
@Service
@RequiredArgsConstructor
public class ReviewsServiceImpl extends ServiceImpl<ReviewsMapper, Reviews>
    implements ReviewsService{

    private  final ReviewsMapper reviewsMapper;
    private  final UsersMapper userRepository;
    private final InstructorsMapper instructorRepository;

    @Override
    public void addReview(ReviewDTO reviewDTO) {
        Users user = userRepository.findById(reviewDTO.getUserId());
        if (user == null || user.getRoleId() != 0) {
            throw new IllegalArgumentException("只有学员可以发表评论");
        }
        Instructors instructor = instructorRepository.findById(reviewDTO.getInstructorId());
        if (instructor == null) {
            throw new IllegalArgumentException("教练不存在");
        }
        int rating = reviewDTO.getRating();
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("评分必须在 1 到 5 之间");
        }
        Reviews review = new Reviews();
        review.setReviewId(UUID.randomUUID().toString());
        review.setUserId(reviewDTO.getUserId());
        review.setInstructorId(reviewDTO.getInstructorId());
        review.setRating(rating);
        review.setComment(reviewDTO.getComment());
        reviewsMapper.save(review);
    }

    @Override
    public List<ReviewVO> getReviewsByInstructorId(String instructorId) {
        return reviewsMapper.selectByInstructorId(instructorId);
    }
}





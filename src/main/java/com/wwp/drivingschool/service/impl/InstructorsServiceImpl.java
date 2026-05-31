package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.mapper.ReviewsMapper;
import com.wwp.drivingschool.pojo.Instructors;
import com.wwp.drivingschool.pojo.dto.InstructorDTO;
import com.wwp.drivingschool.pojo.vo.InstructorRankingVO;
import com.wwp.drivingschool.pojo.vo.ReviewVO;
import com.wwp.drivingschool.service.InstructorsService;
import com.wwp.drivingschool.mapper.InstructorsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
* @author Administrator
* @description 针对表【instructors(教练信息表（教练简历）)】的数据库操作Service实现
* @createDate 2025-04-16 16:42:08
*/
@Service
@RequiredArgsConstructor
public class InstructorsServiceImpl extends ServiceImpl<InstructorsMapper, Instructors>
    implements InstructorsService{

    private final InstructorsMapper instructorMapper;
    private final ReviewsMapper reviewMapper;

    @Override
    public int addInstructor(InstructorDTO dto) {
        return instructorMapper.insert(dto);
    }

    @Override
    public int updateInstructor(InstructorDTO dto) {
        return instructorMapper.updateById(dto);
    }

    @Override
    public int deleteInstructor(String instructorId) {
        return instructorMapper.deleteById(instructorId);
    }

    @Override
    public Page<Instructors> getInstructorsPage(int pageNum, int pageSize, String name, String phoneNumber,String licenseType) {
        QueryWrapper<Instructors> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasText(name)) {
            queryWrapper.like("name", name);
        }
        if (StringUtils.hasText(phoneNumber)) {
            queryWrapper.eq("phone_number", phoneNumber);
        }
        if (StringUtils.hasText(licenseType)) {
            queryWrapper.eq("license_type", licenseType);
        }
        return instructorMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
    }

    @Override
    public List<InstructorRankingVO> getInstructorRankings() {
        List<InstructorRankingVO> rankings = instructorMapper.getInstructorRankings();

        for (InstructorRankingVO ranking : rankings) {
            String instructorId = ranking.getInstructorId();
            List<ReviewVO> reviews = reviewMapper.getReviewsByInstructorId(instructorId);
            ranking.setReviews(reviews);
            ranking.setReviewCount(reviews.size());
        }

        return rankings;
    }


}





package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.pojo.CourseChapter;
import com.wwp.drivingschool.pojo.dto.CourseChapterDTO;
import com.wwp.drivingschool.pojo.dto.CourseChapterUpdateDTO;
import com.wwp.drivingschool.service.CourseChapterService;
import com.wwp.drivingschool.mapper.CourseChapterMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
* @author Administrator
* @description 针对表【course_chapter(课程章节表)】的数据库操作Service实现
* @createDate 2025-05-16 14:58:34
*/
@Service
@RequiredArgsConstructor
public class CourseChapterServiceImpl extends ServiceImpl<CourseChapterMapper, CourseChapter>
    implements CourseChapterService{

    private final CourseChapterMapper chapterMapper;

    @Override
    public List<CourseChapter> getAllChapters(String courseId) {
        return chapterMapper.selectByCourseId(courseId);
    }

    @Override
    public void addCourseChapter(CourseChapterDTO dto) {
        CourseChapter chapter = new CourseChapter();
        chapter.setCourseId(dto.getCourseId());
        chapter.setTitle(dto.getTitle());
        chapter.setSort(Collections.max(chapterMapper.selectList(null), Comparator.comparing(CourseChapter::getSort)).getSort() + 1);
        chapterMapper.insert(chapter);
    }

    @Override
    public void updateCourseChapter(CourseChapterUpdateDTO dto) {
        CourseChapter chapter = chapterMapper.selectById(dto.getId());
        if (chapter == null) {
            throw new IllegalArgumentException("找不到该章节");
        }
        if (dto.getTitle() != null) {
            chapter.setTitle(dto.getTitle());
        }
        if (dto.getSort() != null) {
            chapter.setSort(dto.getSort());
        }
        chapterMapper.updateById(chapter);
    }

    @Override
    public void deleteChapterById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("章节ID非法");
        }
        CourseChapter chapter = chapterMapper.selectById(id);
        if (chapter == null) {
            throw new IllegalArgumentException("找不到该章节");
        }
        chapterMapper.deleteById(id);
    }
}





package com.wwp.drivingschool.enums;

/**
 * @author ${王遗芃}
 * @date 2025/5/30 10:44
 */
public enum CourseEnum {

    SUBJECT_ONE("科目一", 181),
    SUBJECT_TWO("科目二", 40),
    SUBJECT_THREE("科目三", 25),
    SUBJECT_FOUR("科目四", 181);

    private final String courseName;
    private final int totalHours;

    CourseEnum(String courseName, int totalHours) {
        this.courseName = courseName;
        this.totalHours = totalHours;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getTotalHours() {
        return totalHours;
    }

    /**
     * 根据课程名称获取枚举对象
     * @param courseName 课程名称
     * @return 对应的枚举，若不存在返回 null
     */
    public static CourseEnum fromCourseName(String courseName) {
        for (CourseEnum course : values()) {
            if (course.getCourseName().equals(courseName)) {
                return course;
            }
        }
        return null;
    }
}
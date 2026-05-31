package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.dto.RegistrationMaterialQueryDTO;
import com.wwp.drivingschool.pojo.dto.RegistrationWithMaterialsDTO;
import com.wwp.drivingschool.pojo.vo.AssignmentVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Map;

/**
* @author Administrator
* @description 针对表【registrations(学员报名信息表)】的数据库操作Mapper
* @createDate 2025-04-16 17:50:43
* @Entity com.wwp.drivingschool.pojo.Registrations
*/
@Mapper
public interface RegistrationsMapper extends BaseMapper<Registrations> {

    @Update("update registrations set status = 1 where registration_id = #{registrationId}")
    boolean submitRegistration(String registrationId);

    @Select("select registration_id from registrations where user_id = #{userId}")
    String seleteRegistrationId(@Param("userId") String userId);

    IPage<Map<String, Object>> selectRegistrationsWithMaterialsByCondition(Page<?> page, @Param("query") RegistrationMaterialQueryDTO query);

    boolean approved(String registrationId, java.lang.Integer status);

    Registrations getByUserId(@Param("userId") String userId);

    RegistrationWithMaterialsDTO getAll(String userId);

    IPage<AssignmentVO> selectRegistrations(Page<Registrations> registrationsPage, @Param("name")String name, @Param("status")Integer status, @Param("instructorId")String instructorId);

    @Select("SELECT registration_id FROM registrations WHERE user_id = #{userId}")
    String selectRegistrationIdByUserId(@Param("userId") String userId);

    @Select("SELECT user_id FROM registrations WHERE registration_id = #{registrationId}")
    String selectUserIdByRegistrationId(@Param("registrationId") String registrationId);
}





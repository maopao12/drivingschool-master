package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.Users;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.InstructorUserQueryDTO;
import com.wwp.drivingschool.pojo.dto.ResetPasswordDTO;
import com.wwp.drivingschool.pojo.dto.UserDTO;
import com.wwp.drivingschool.pojo.dto.UserInfoDTO;

/**
* @author Administrator
* @description 针对表【users(学员基本信息表)】的数据库操作Service
* @createDate 2025-04-09 13:19:11
*/
public interface UsersService extends IService<Users> {

    Result addUser(UserDTO userDTO);

    Result deleteUser(String userId);

    Result updateUser(String userId, UserDTO userDTO);

    Result getUser(String userId);

    Result getAllUsers();

    Result getUsersByName(String name, int page, int size,Integer roleId);

    Users login(String username, String password, Integer roleId);

    Page<UserInfoDTO> getUsersByInstructorId(InstructorUserQueryDTO dto);

    void resetPassword(ResetPasswordDTO dto);
}

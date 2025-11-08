package org.example.learnsrpingboot.controller;


import lombok.RequiredArgsConstructor;
import org.example.learnsrpingboot.qo.AddUsersQo;
import org.example.learnsrpingboot.service.IUserService;
import org.example.learnsrpingboot.vo.QueryUsersVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * Users and global privileges 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-11-04
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final IUserService userService;

    /**
        添加用户
     */
    @PostMapping("/adduser")
    public String addUser(@RequestBody AddUsersQo addUsersQo){
        return userService.AddUsers(addUsersQo);
    }

    /**
        查询所有用户
     */
    @GetMapping("/queryUsers")
    public List<QueryUsersVo> addUser(){
        return userService.queryUsersList();
    }

    /**
        根据手机号查询用户
     */
    @GetMapping("/queryUserByPhoneNumber")
    public QueryUsersVo queryUserByPhoneNumber(@RequestParam String phoneNumber){
        return userService.queryUserByPhoneNumber(phoneNumber);
    }

    /**
        根据用户名删除用户
     */
    @GetMapping("/deleteUserByName")
    public String deleteUserByName(@RequestParam String userName){
        return userService.deleteUserByName(userName);
    }

    /**
        根据用户名修改用户手机号
     */
    @GetMapping("/updateUserPhoneNumberByName")
    public String updateUserPhoneNumberByName(@RequestParam String userName, @RequestParam String phoneNumber){
        return userService.updateUserPhoneNumberByName(userName,phoneNumber);
    }

}

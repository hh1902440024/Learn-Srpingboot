package org.example.learnsrpingboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.learnsrpingboot.domain.User;
import org.example.learnsrpingboot.mapper.UserMapper;
import org.example.learnsrpingboot.qo.AddUsersQo;
import org.example.learnsrpingboot.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.learnsrpingboot.vo.QueryUsersVo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * Users and global privileges 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-11-04
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
    /*
        添加用户
     */
    @Override
    public String AddUsers(AddUsersQo addUsersQo){

    if (addUsersQo.getName() == null){
        addUsersQo.setName("yonghu123");
    }

    LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<User>();
    queryWrapper.eq(User::getName,addUsersQo.getName());
    User queryUserByName = getOne(queryWrapper);

    User newUser;
    if (queryUserByName == null){
        newUser = new User();
        newUser.setName(addUsersQo.getName());
        newUser.setAge(addUsersQo.getAge());
        newUser.setPhonenumber(addUsersQo.getPhonenumber());
        try {
            this.save(newUser);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }else  {
        newUser = queryUserByName;
    }

    return addUsersQo.getName()+"创建成功";
    }

    /*
        查询所有用户
     */
    @Override
    public List<QueryUsersVo> queryUsersList(){
        //先创建好待返回的Vo列表
        List<QueryUsersVo> queryUsersVoList = new ArrayList<>();

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        //查询所有用户就不需要条件了
        //List接受查询到的所有用户列表
        List<User> userList = list(queryWrapper);

        //遍历查询到的所有用户列表
        for (User user : userList) {
            //创建Vo对象
            QueryUsersVo queryUsersVo = new QueryUsersVo();
            //依次给刚刚创建的对象的字段赋值
            queryUsersVo.setId(user.getId());
            queryUsersVo.setName(user.getName());
            queryUsersVo.setAge(user.getAge());
            queryUsersVo.setPhonenumber(user.getPhonenumber());
            queryUsersVo.setCreatetime(user.getCreatetime());
            //依次放入用户列表
            queryUsersVoList.add(queryUsersVo);
        }

        //返回VO列表（类型需要和”public List<QueryUsersVo> queryUsersList(){“中的”List<QueryUsersVo>“对应）
        return queryUsersVoList;
    }

    /*
        根据手机号查询单个用户
     */
    @Override
    public QueryUsersVo queryUserByPhoneNumber(String phoneNumber) {
        //先创建好待返回的Vo对象
        QueryUsersVo queryUsersVo = new QueryUsersVo();

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getPhonenumber,phoneNumber);
        //用 LambdaQueryWrapper<User>中的<>里面规定的类型接收查询
        User queryUserByPhoneNumber = getOne(queryWrapper);

        queryUsersVo.setId(queryUserByPhoneNumber.getId());
        queryUsersVo.setName(queryUserByPhoneNumber.getName());
        queryUsersVo.setAge(queryUserByPhoneNumber.getAge());
        queryUsersVo.setPhonenumber(queryUserByPhoneNumber.getPhonenumber());
        queryUsersVo.setCreatetime(queryUserByPhoneNumber.getCreatetime());

        return queryUsersVo;
    }

    /*
        根据用户名删除用户
     */
    @Override
    public String deleteUserByName(String userName){
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getName,userName);
        User queryUserByName = getOne(queryWrapper);

        if (queryUserByName == null){
            return "用户不存在";
        }else {
            removeById(queryUserByName.getId());
            return "删除用户成功";
        }

    }

    /*
        根据用户名修改用户手机号
     */
    @Override
    public String updateUserPhoneNumberByName(String userName, String phoneNumber){
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getName,userName);
        User queryUserByName = getOne(queryWrapper);

        if(queryUserByName.getPhonenumber().equals(phoneNumber)) {
            return "手机号未改变";
        }
        queryUserByName.setPhonenumber(phoneNumber);
        updateById(queryUserByName);
        return "修改用户手机号成功";
    }

}

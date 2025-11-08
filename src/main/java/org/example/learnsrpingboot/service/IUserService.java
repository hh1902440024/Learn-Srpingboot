package org.example.learnsrpingboot.service;

import org.example.learnsrpingboot.domain.User;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.learnsrpingboot.qo.AddUsersQo;
import org.example.learnsrpingboot.vo.QueryUsersVo;

import java.util.List;

/**
 * <p>
 * Users and global privileges 服务类
 * </p>
 *
 * @author author
 * @since 2025-11-04
 */
public interface IUserService extends IService<User> {

    String AddUsers(AddUsersQo addUsersQo);

    List<QueryUsersVo> queryUsersList();

    QueryUsersVo queryUserByPhoneNumber(String phoneNumber);

    /*
            根据用户名删除用户
         */
    String deleteUserByName(String userName);

    /*
            根据用户名修改用户手机号
         */
    String updateUserPhoneNumberByName(String userName, String phoneNumber);
}

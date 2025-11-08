package org.example.learnsrpingboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.learnsrpingboot.domain.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * Users and global privileges Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-11-04
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}

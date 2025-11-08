package org.example.learnsrpingboot.vo;

import lombok.Data;

/**
 * @Author: chendq
 * @CreateTime: 2025-11-04  21:18
 * @Description: 查询用户Vo
 * @Version: 1.0
 */
@Data
public class QueryUsersVo {

    private String id;

    private String name;

    private String age;

    private String phonenumber;

    private String createtime;
}
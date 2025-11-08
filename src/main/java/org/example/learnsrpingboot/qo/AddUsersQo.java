package org.example.learnsrpingboot.qo;

import lombok.Data;

/**
 * @Author: chendq
 * @CreateTime: 2025-11-04  21:20
 * @Description:
 * @Version: 1.0
 */
@Data
public class AddUsersQo {
    private String name;

    private String age;

    private String phonenumber;
}
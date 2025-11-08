package org.example.learnsrpingboot.domain;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * Users and global privileges
 * </p>
 *
 * @author author
 * @since 2025-11-04
 */
// 自动生成get()和set()方法
@Data
// 有参构造
@AllArgsConstructor
// 无参构造
@NoArgsConstructor
//@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("users")
//@ApiModel(value="User对象", description="Users and global privileges")
public class User implements Serializable {

    @TableId(type = IdType.AUTO)
    private String id;

    private String name;

    private String age;

    private String phonenumber;

    @TableField("create_time")
    private  String createtime;


//    private static final long serialVersionUID = 1L;
//
//    @TableId(value = "Host", type = IdType.AUTO)
//    private String Host;
//
//    private String User;
//
//    private String selectPriv;
//
//    private String insertPriv;
//
//    private String updatePriv;
//
//    private String deletePriv;
//
//    private String createPriv;
//
//    private String dropPriv;
//
//    private String reloadPriv;
//
//    private String shutdownPriv;
//
//    private String processPriv;
//
//    private String filePriv;
//
//    private String grantPriv;
//
//    private String referencesPriv;
//
//    private String indexPriv;
//
//    private String alterPriv;
//
//    private String showDbPriv;
//
//    private String superPriv;
//
//    private String createTmpTablePriv;
//
//    private String lockTablesPriv;
//
//    private String executePriv;
//
//    private String replSlavePriv;
//
//    private String replClientPriv;
//
//    private String createViewPriv;
//
//    private String showViewPriv;
//
//    private String createRoutinePriv;
//
//    private String alterRoutinePriv;
//
//    private String createUserPriv;
//
//    private String eventPriv;
//
//    private String triggerPriv;
//
//    private String createTablespacePriv;
//
//    private String sslType;
//
//    private Blob sslCipher;
//
//    private Blob x509Issuer;
//
//    private Blob x509Subject;
//
//    private Integer maxQuestions;
//
//    private Integer maxUpdates;
//
//    private Integer maxConnections;
//
//    private Integer maxUserConnections;
//
//    private String plugin;
//
//    private String authenticationString;
//
//    private String passwordExpired;
//
//    private LocalDateTime passwordLastChanged;
//
//    private Integer passwordLifetime;
//
//    private String accountLocked;
//
//    private String createRolePriv;
//
//    private String dropRolePriv;
//
//    private Integer passwordReuseHistory;
//
//    private Integer passwordReuseTime;
//
//    private String passwordRequireCurrent;
//
//    private String userAttributes;


}

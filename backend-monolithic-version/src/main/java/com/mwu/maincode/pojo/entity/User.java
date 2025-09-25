package com.mwu.maincode.pojo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 账号
     */
    @Column( name = "userAccount")
    private String userAccount;

    /**
     * 密码
     */
    @Column(name = "userPassword")
    private String userPassword;

    /**
     * 用户昵称
     */
    @Column(name = "userName")
    private String userName;

    /**
     * 用户头像
     */
    @Column(name = "userAvatar")
    private String userAvatar;

    /**
     * 用户简介
     */
    @Column(name = "userProfile")
    private String userProfile;

    /**
     * 用户角色：user/admin
     */
    @Column(name = "userRole")
    private String userRole;

    /**
     * 编辑时间
     */
    @Column(name = "editTime")
    private LocalDateTime editTime;

    /**
     * 创建时间
     */
    @Column(name = "createTime")
    @CreationTimestamp
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column(name = "updateTime")
    @UpdateTimestamp
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    @Column(name = "isDelete")
    private Integer isDelete = 0;


}

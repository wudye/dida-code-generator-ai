package com.mwu.maincode.pojo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "app")
public class App implements Serializable {


    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    /**
     * 应用名称
     */
    @Column(name = "appName")
    private String appName;

    /**
     * 应用封面
     */
    private String cover;

    /**
     * 应用初始化的 prompt
     */
    @Column(name = "initPrompt")
    private String initPrompt;

    /**
     * 代码生成类型（枚举）
     */
    @Column(name = "codeGenType")
    private String codeGenType;

    /**
     * 部署标识
     */
    @Column(name = "deployKey")
    private String deployKey;

    /**
     * 部署时间
     */
    @Column(name = "deployedTime")
    private LocalDateTime deployedTime;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 创建用户id
     */
    @Column(name = "userId")
    private Long userId;

    /**
     * 编辑时间
     */
    @Column(name = "editTime")
    @UpdateTimestamp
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



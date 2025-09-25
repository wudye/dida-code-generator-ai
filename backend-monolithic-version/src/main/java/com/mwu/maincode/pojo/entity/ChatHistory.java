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
@Table(name = "chat_history")
public class ChatHistory implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    /**
     * 消息
     */
    private String message;

    /**
     * user/ai
     */
    @Column(name = "messageType")
    private String messageType;

    /**
     * 应用id
     */
    @Column(name = "appId")
    private Long appId;

    /**
     * 创建用户id
     */
    @Column(name = "userId")
    private Long userId;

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

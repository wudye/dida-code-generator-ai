package com.mwu.maincode.pojo.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum UserRoleEnum {
    USER("user", "user"),
    ADMIN("admin", "admin");


    private final String text;

    private final String value;

    UserRoleEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

//    这是“枚举单例模式”（Enum Singleton Pattern）的应用。
//    通过枚举类型定义常量，每个常量都是唯一且不可变的实例，常用于表示一组固定角色或状态。
//    枚举本身保证了线程安全和唯一性，常见于权限、状态等场景的设计
    public static UserRoleEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (UserRoleEnum anEnum : UserRoleEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }

}

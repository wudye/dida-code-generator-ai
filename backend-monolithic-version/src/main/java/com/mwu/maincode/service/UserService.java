package com.mwu.maincode.service;

import com.mwu.maincode.pojo.entity.User;
import com.mwu.maincode.pojo.requests.UserQueryRequest;
import com.mwu.maincode.pojo.vo.LoginUserVO;
import com.mwu.maincode.pojo.vo.UserVO;
import dev.langchain4j.agent.tool.P;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    User getLoginUser(HttpServletRequest request);

    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    LoginUserVO getLoginUserVO(User loginUser);

    boolean userLogout(HttpServletRequest request);

    long save(User user);

    String getEncryptPassword(String defaultPassword);

    User getById(long id);

    UserVO getUserVO(User user);

    void removeById(Long id);

    void updateById(User user);

    Page<User> findByPage(UserQueryRequest userQueryRequest);

//    /**
//     * 获取脱敏的已登录用户信息
//     *
//     * @return
//     */
//    LoginUserVO getLoginUserVO(User user);
//
//    /**
//     * 用户登录
//     *
//     * @param userAccount  用户账户
//     * @param userPassword 用户密码
//     * @param request
//     * @return 脱敏后的用户信息
//     */
//    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);
//
//    /**
//     * 获取当前登录用户
//     *
//     * @param request
//     * @return
//     */
//    User getLoginUser(HttpServletRequest request);
//
//    /**
//     * 获取脱敏后的用户信息
//     *
//     * @param user 用户信息
//     * @return
//     */
//    UserVO getUserVO(User user);
//
//    /**
//     * 获取脱敏后的用户信息（分页）
//     *
//     * @param userList 用户列表
//     * @return
//     */
//    List<UserVO> getUserVOList(List<User> userList);
//
//    /**
//     * 用户注销
//     *
//     * @param request
//     * @return 退出登录是否成功
//     */
//    boolean userLogout(HttpServletRequest request);
//
//    /**
//     * 根据查询条件构造数据查询参数
//     *
//     * @param userQueryRequest
//     * @return
//     */
//    QueryWrapper getQueryWrapper(UserQueryRequest userQueryRequest);
//
//    /**
//     * 加密
//     *
//     * @param userPassword 用户密码
//     * @return 加密后的用户密码
//     */
//    String getEncryptPassword(String userPassword);
}


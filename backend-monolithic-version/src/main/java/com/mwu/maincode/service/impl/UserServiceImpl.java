package com.mwu.maincode.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.mwu.maincode.exception.ThrowUtils;
import com.mwu.maincode.pojo.entity.User;
import com.mwu.maincode.exception.BusinessException;
import com.mwu.maincode.exception.ErrorCode;
import com.mwu.maincode.pojo.constant.UserConstant;
import com.mwu.maincode.pojo.enums.UserRoleEnum;
import com.mwu.maincode.pojo.requests.UserQueryRequest;
import com.mwu.maincode.pojo.vo.LoginUserVO;
import com.mwu.maincode.pojo.vo.UserVO;
import com.mwu.maincode.repository.UserRepository;
import com.mwu.maincode.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {

        if (StrUtil.hasBlank(userAccount, userPassword, checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }
        if (userAccount.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号长度过短");
        }
        if (userPassword.length() < 8 || checkPassword.length() < 8) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "密码长度过短");
        }
        if (!userPassword.equals(checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "两次输入的密码不一致");
        }

        Optional<User> queryUser = userRepository.findByUserAccount(userAccount);
        if(queryUser.isPresent()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号已存在");
        }
        String encryptPassword = getEncryptPassword(userPassword);

        User user = User.builder()
                .userAccount(userAccount)
                .userPassword(encryptPassword)
                .userRole(UserRoleEnum.USER.getValue())
                .userName("new user" + userAccount)
                .build();
        userRepository.save(user);
        return user.getId();


    }

    @Override
    public User getLoginUser(HttpServletRequest request) {

        Object userObj = request.getSession().getAttribute(UserConstant.USER_LOGIN_STATE);
        User currentUser = (User) userObj;
        if (currentUser == null || currentUser.getId() == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        long userId = currentUser.getId();
        Optional<User> queryUser = userRepository.findById(userId);
        if (queryUser.isEmpty()) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        return queryUser.get();
    }

    @Override
    public LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request) {
        if (userAccount.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号长度过短");
        }
        if (userPassword.length() < 8) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "密码长度过短");
        }
        Optional<User> queryUser = userRepository.findByUserAccount(userAccount);
        if (queryUser.isEmpty()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户不存在");
        }
        String  encryptPassword = getEncryptPassword(userPassword);
        if (!encryptPassword.equals(queryUser.get().getUserPassword())) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "密码错误");
        }
        request.getSession().setAttribute(UserConstant.USER_LOGIN_STATE, queryUser.get());
        LoginUserVO loginUserVO = new LoginUserVO();
        loginUserVO.setId(queryUser.get().getId());
        loginUserVO.setUserName(queryUser.get().getUserName());
        loginUserVO.setUserRole(queryUser.get().getUserRole());

        loginUserVO.setUserAvatar(queryUser.get().getUserAvatar());
        return loginUserVO;



    }

    @Override
    public LoginUserVO getLoginUserVO(User loginUser) {

        LoginUserVO loginUserVO = new LoginUserVO();
        loginUserVO.setId(loginUser.getId());
        loginUserVO.setUserName(loginUser.getUserName());
        loginUserVO.setUserRole(loginUser.getUserRole());
        loginUserVO.setUserAccount(loginUser.getUserAccount());

        return loginUserVO;

    }

    @Override
    public boolean userLogout(HttpServletRequest request) {
        Object userObj = request.getSession().getAttribute(UserConstant.USER_LOGIN_STATE);
        if (userObj == null) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "未登录");
        }
        request.getSession().removeAttribute(UserConstant.USER_LOGIN_STATE);
        return true;

    }

    @Override
    public long save(User user) {
         userRepository.save(user);
         Optional<User> userOptional = userRepository.findByUserAccount(user.getUserAccount());


         if (userOptional.isEmpty()) {
             throw new BusinessException(ErrorCode.OPERATION_ERROR, "用户不存在");
         }
        return userOptional.get().getId();
    }

    public String getEncryptPassword (String userPassword) {
        final String SALT = "ai";
        return DigestUtils.md5DigestAsHex((userPassword + SALT).getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public User getById(long id) {

        return userRepository.findById(id).orElse(null);
    }

    @Override
    public UserVO getUserVO(User user) {
        if (user == null) {
            return null;
        }
        UserVO userVO = new UserVO();
        BeanUtil.copyProperties(user, userVO);
        return userVO;
    }

    @Override
    public void removeById(Long id) {

        Optional<User> userOptional = userRepository.findById(id);
        userOptional.ifPresent(userRepository::delete);
    }

    @Override
    public void updateById(User user) {
        try {
            userRepository.save(user);
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "更新失败");
        }
    }

    @Override
    public Page<User> findByPage(UserQueryRequest userQueryRequest) {
        ThrowUtils.throwIf(userQueryRequest == null, ErrorCode.PARAMS_ERROR);

        int pageNum = userQueryRequest.getPageNum();
        int pageSize = userQueryRequest.getPageSize();
        Pageable pageable = PageRequest.of(pageNum, pageSize);
        Page<User> userPage = userRepository.findAll(pageable);

        return userPage;



    }


}

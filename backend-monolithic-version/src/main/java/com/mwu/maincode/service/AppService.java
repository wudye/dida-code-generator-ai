package com.mwu.maincode.service;

import com.mwu.maincode.pojo.entity.User;
import reactor.core.publisher.Flux;

public interface AppService {
    Flux<String> chatToGenCode(Long appId, String message, User loginUser);
}

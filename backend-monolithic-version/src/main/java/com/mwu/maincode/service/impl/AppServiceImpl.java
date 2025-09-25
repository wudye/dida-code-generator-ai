package com.mwu.maincode.service.impl;

import com.mwu.maincode.pojo.entity.User;
import com.mwu.maincode.repository.AppRepository;
import com.mwu.maincode.service.AppService;
import com.mwu.maincode.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AppServiceImpl implements AppService {

//    If deployHost is set to http://localhost and the generated deployKey
//    // is abc123, then after deploying an app, the access URL will be:
//
//    This means you can open this URL in your browser to access the deployed
//    application. The actual deploy key will be different for each app, but the
//    base host comes from deployHost.
    @Value("${code.deploy-host:http://localhost}")
    private String deployHost;

    @Resource
    private AppRepository appRepository;
    @Resource
    private UserService userService;

//    @Resource
//    private AiCodeGeneratorFacade aiCodeGeneratorFacade;
//
//    @Resource
//    private ChatHistoryService chatHistoryService;
//
//    @Resource
//    private StreamHandlerExecutor streamHandlerExecutor;
//
//    @Resource
//    private VueProjectBuilder vueProjectBuilder;
//
//    @Resource
//    private ScreenshotService screenshotService;
//
//    @Resource
//    private AiCodeGenTypeRoutingServiceFactory aiCodeGenTypeRoutingServiceFactory
//    @Override
    public Flux<String> chatToGenCode(Long appId, String message, User loginUser) {
        return null;
    }
}

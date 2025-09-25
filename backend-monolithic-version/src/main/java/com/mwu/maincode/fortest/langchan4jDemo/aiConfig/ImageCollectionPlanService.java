package com.mwu.maincode.fortest.langchan4jDemo.aiConfig;

import com.mwu.maincode.fortest.langchan4jDemo.model.ImageCollectionPlan;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import org.springframework.stereotype.Service;

@Service
public interface ImageCollectionPlanService {

    /**
     * 根据用户提示词分析需要收集的图片类型和参数
     */
//    方法名 planImageCollection 表明该方法的功能是规划图片收集。
//    参数 userPrompt 是一个字符串，表示用户提供的提示词。
//    返回值类型是 ImageCollectionPlan，这是一个自定义类，可能包含图片收集计划的详细信息（如图片类型、数量、参数等）。
//    @UserMessage 是另一个自定义注解，表明该参数是用户输入的消息。
//    该注解的作用是标记用户输入内容，以便在方法调用时将其传递给某个处理逻辑（如 AI 模型或服务）。
    @SystemMessage(fromResource = "prompt/image-collection-plan-system-prompt.txt")
    ImageCollectionPlan planImageCollection(@UserMessage String userPrompt);
}

package com.mwu.maincode.fortest.langchan4jDemo;

import com.mwu.maincode.fortest.langchan4jDemo.flows.CodeGenWorkflow;
import com.mwu.maincode.fortest.langchan4jDemo.state.WorkflowContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 工作流 SSE 控制器
 * 演示 LangGraph4j 工作流的流式输出功能
 */
@RestController
@RequestMapping("/workflow")
@Slf4j
public class WorkflowSseController {

    @PostMapping("/execute")
    public WorkflowContext executeWorkflow(@RequestParam  String prompt) {
        log.info("Received workflow execution request with prompt: {}", prompt);
        // 这里可以调用 LangGraph4j 的工作流执行方法，并返回结果
        return new CodeGenWorkflow().executeWorkflow(prompt);

    }
}

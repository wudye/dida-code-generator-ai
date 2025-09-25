package com.mwu.maincode.fortest.langchan4jDemo.test1;


import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
public class DemoWorkflowSseController {

    // 模拟工作流执行器
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    /**
     * 订阅工作流状态更新
     */
    @GetMapping(value = "/workflow/{id}/updates", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribeToWorkflowUpdates(@PathVariable String id) {
        SseEmitter emitter = new SseEmitter(60_000L); // 超时时间 60 秒

        // 模拟异步任务推送状态更新
        executor.execute(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    Thread.sleep(1000); // 模拟任务执行延迟
                    String eventData = "Workflow " + id + " - Step " + i + "/5 completed";

                    // 发送事件到客户端
                    emitter.send(SseEmitter.event()
                            .name("workflow-update") // 事件名称
                            .data(eventData));      // 事件数据
                }
                emitter.complete(); // 标记事件流结束
            } catch (IOException | InterruptedException e) {
                emitter.completeWithError(e); // 推送失败
            }
        });

        return emitter;
    }
}

工作流 SSE 控制器（Workflow SSE Controller）是一种基于 Server-Sent Events (SSE) 技术的控制器，用于实现服务器向客户端推送工作流（Workflow）的实时状态更新。SSE 是一种轻量级的 HTTP 协议，允许服务器主动向客户端发送事件流（Event Stream），适用于需要实时通知的场景（如任务进度、状态变更等）。

核心功能
实时推送：服务器主动推送工作流的状态变更（如任务开始、完成、失败等）。
长连接：基于 HTTP 的长连接，减少频繁轮询的开销。
事件驱动：客户端通过监听特定事件（如 workflow-update ）来响应状态变化。
示例代码
以下是一个基于 Spring Boot 的 WorkflowSseController 实现示例：

1. 控制器类
   Java
   插入
   复制
   新建文件
   保存
   应用代码
   package com.mwu.maincode.fortest.langchan4jDemo;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
public class WorkflowSseController {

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
2. 客户端调用
   客户端可以通过以下方式监听事件流：

Javascript
插入
复制
新建文件
保存
应用代码
const eventSource = new EventSource("http://localhost:8080/workflow/123/updates");

eventSource.addEventListener("workflow-update", (event) => {
console.log("Received update:", event.data);
});

eventSource.onerror = (error) => {
console.error("EventSource failed:", error);
};
3. 输出示例
   客户端会收到如下事件流：

插入
复制
新建文件
保存
应用代码
event: workflow-update
data: Workflow 123 - Step 1/5 completed

event: workflow-update
data: Workflow 123 - Step 2/5 completed
...
适用场景
任务进度监控：实时显示长时间运行任务的进度。
审批流程：推送审批状态变更（如通过/拒绝）。
数据同步：通知客户端数据已更新。
如果需要扩展功能（如支持多工作流、持久化事件等），可以结合数据库或消息队列（如 Redis/Kafka）实现。

SseEmitter 是 Spring Web 提供的服务端推送（Server-Sent Events, SSE）工具类，用于在 HTTP 长连接中向前端持续发送事件消息。常用于实时通知、进度推送等场景。
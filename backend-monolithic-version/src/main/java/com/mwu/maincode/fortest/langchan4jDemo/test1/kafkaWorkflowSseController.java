package com.mwu.maincode.fortest.langchan4jDemo.test1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class kafkaWorkflowSseController {

    @Autowired
    private KafkaWorkflowService kafkaWorkflowService;

    private final Map<String, SseEmitter> emitters = new ConcurrentHashMap<>();

    @Autowired
    private KafkaWorkflowEventProducer kafkaWorkflowEventProducer;
//    /**
//     * 订阅工作流事件
//     */
//    @GetMapping(value = "/workflow2/{id}/updates", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
//    public SseEmitter subscribeToWorkflow(@PathVariable String id) {
//        SseEmitter emitter = new SseEmitter(60_000L);
//        emitters.put(id, emitter);
//        kafkaWorkflowService.executeWorkflow(id); // 启动工作流
//        kafkaWorkflowService.executeEndWorkflow(id);
//
//        emitter.onCompletion(() -> emitters.remove(id));
//        emitter.onTimeout(() -> emitters.remove(id));
//
//        return emitter;
//    }

    @GetMapping(value = "/workflow3/{id}/updates", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribeToWorkflow2(@PathVariable String id) {
        SseEmitter emitter = new SseEmitter(60000L); // 20秒超时
        emitters.put(id, emitter);
//        new Thread(() -> {
//            try {
//                kafkaWorkflowService.executeEndWorkflow(id);
//            } catch (Exception e) {
//                emitter.completeWithError(e);
//            }
//        }).start();
        kafkaWorkflowService.executeWorkflow(id);


        emitter.onCompletion(() -> {
            System.out.println("Emitter completed for: " + id);
            emitters.remove(id);
        });
        emitter.onTimeout(() -> {
            System.out.println("Emitter timeout for: " + id);
            emitters.remove(id);
        });

        return emitter;
    }
    @GetMapping(value = "/workflow4/{id}/updates", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribeToWorkflow3(@PathVariable String id) {
        SseEmitter emitter = new SseEmitter(60000L); // 20秒超时
        emitters.put(id, emitter);

        kafkaWorkflowService.executeEndWorkflow(id);


        emitter.onCompletion(() -> {
            System.out.println("Emitter completed for: " + id);
            emitters.remove(id);
        });
        emitter.onTimeout(() -> {
            System.out.println("Emitter timeout for: " + id);
            emitters.remove(id);
        });

        return emitter;
    }


    /**
     * Kafka 监听器：消费事件并推送给客户端
     */
    @KafkaListener(topics = "workflow-events")
    public void handleWorkflowEvent(
            @Payload String eventData,
            @Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String workflowId) {

        System.out.println("Received event: " + eventData + ", workflowId: " + workflowId);
        System.out.println("Current emitters: " + emitters.keySet());
        SseEmitter emitter = emitters.get(workflowId);
        if (emitter != null) {
            try {
                emitter.send(SseEmitter.event()
                        .name("workflow-update")
                        .data(eventData));
                System.out.println(eventData);
                if ("END".equals(eventData)) {
                    emitter.complete(); // 收到 END 后关闭连接
                }
            } catch (IOException e) {
                emitter.completeWithError(e);
            }
        }
    }
}

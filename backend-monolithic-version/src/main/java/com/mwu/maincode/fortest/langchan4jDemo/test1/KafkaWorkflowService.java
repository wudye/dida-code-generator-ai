package com.mwu.maincode.fortest.langchan4jDemo.test1;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaWorkflowService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

//    @Resource
//    private KafkaWorkflowEventProducer kafkaWorkflowEventProducer;
//

    public void executeWorkflow(String workflowId) {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(1000);
                String eventData = "Workflow " + workflowId + " - Step " + i + "/5 completed";

                kafkaTemplate.send("workflow-events", workflowId, eventData);
//                kafkaWorkflowEventProducer.sendWorkflowEvent(workflowId, eventData);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
//        kafkaWorkflowEventProducer.sendWorkflowEvent(workflowId, "END");
    }

    public void executeEndWorkflow(String workflowId) {


// 在 KafkaWorkflowEventProducer 中确保类似这样的调用
       kafkaTemplate.send("workflow-events", workflowId, "END");



    }


}




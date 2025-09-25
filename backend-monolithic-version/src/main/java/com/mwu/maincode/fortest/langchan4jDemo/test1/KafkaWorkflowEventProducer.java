package com.mwu.maincode.fortest.langchan4jDemo.test1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaWorkflowEventProducer {
    private static final String TOPIC = "my_topic";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendWorkflowEvent(String workflowId, String eventData) {
        kafkaTemplate.send("workflow-events", workflowId, eventData);
    }
}

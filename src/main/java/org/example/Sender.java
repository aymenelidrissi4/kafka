package org.example;

import org.springframework.kafka.core.KafkaTemplate;

public class Sender {

    private final KafkaTemplate<Integer, String> template;

    public Sender(KafkaTemplate<Integer, String> template) {
        this.template = template;
    }

    public void send(String toSend, int key) {
        template.send("topic1", key, toSend);
    }

}


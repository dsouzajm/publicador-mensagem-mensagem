package br.com.dsouzajm.publicador_consumidor_mensagem.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String topic, String message) {
        log.info("A enviar mensagem: '{}' para o tópico: '{}'", message, topic);
        kafkaTemplate.send(topic, message);
    }
}

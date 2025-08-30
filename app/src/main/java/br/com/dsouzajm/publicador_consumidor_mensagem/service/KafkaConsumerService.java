package br.com.dsouzajm.publicador_consumidor_mensagem.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "meu-topico", groupId = "meu-grupo")
    public void consume(String message) {
        log.info("<<< Mensagem recebida: '{}'", message);
    }
}

package co.com.sofka.ms_clientes.kafka;

import co.com.sofka.ms_clientes.dto.ClienteEventDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "cliente-topic";

    public void enviarClienteEvent(ClienteEventDTO clienteEventDTO) {
        kafkaTemplate.send(TOPIC, clienteEventDTO);
    }
}
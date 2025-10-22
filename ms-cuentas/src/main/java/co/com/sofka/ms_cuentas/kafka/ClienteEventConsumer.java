package co.com.sofka.ms_cuentas.kafka;

import co.com.sofka.ms_cuentas.dto.ClienteEventDTO;
import co.com.sofka.ms_cuentas.service.ClienteSnapshotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteEventConsumer {

    private final ClienteSnapshotService clienteSnapshotService;

    @KafkaListener(topics = "cliente-topic", groupId = "cliente-persona-group", containerFactory = "kafkaListenerContainerFactory")
    public void escucharClienteCreado(ClienteEventDTO dto) {
        log.info("<<<\nKAFKA RECEIVED: {}", dto);
        clienteSnapshotService.manejarCliente(dto);
    }

}

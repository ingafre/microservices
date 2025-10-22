package co.com.sofka.ms_cuentas.service.impl;

import co.com.sofka.ms_cuentas.dto.CuentaDTO;
import co.com.sofka.ms_cuentas.model.Cuenta;
import co.com.sofka.ms_cuentas.repository.CuentaRepository;
import co.com.sofka.ms_cuentas.service.CuentaService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository repository;

    @Override
    public Cuenta crear(CuentaDTO dto) {
        return repository.save(dtoToEntity(dto));
    }

    @Override
    public List<Cuenta> listar() {
        return repository.findAll(Sort.by("id"));
    }

    @Override
    public Cuenta obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada con id " + id));
    }

    @Override
    public Cuenta actualizar(CuentaDTO dto, Long id) {
        Cuenta cuentaExistente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada con id " + id));

        cuentaExistente.setNumeroCuenta(dto.numeroCuenta());
        cuentaExistente.setTipoCuenta(dto.tipoCuenta());
        cuentaExistente.setSaldoInicial(dto.saldoInicial());
        cuentaExistente.setEstado(dto.estado());
        cuentaExistente.setClienteId(dto.clienteId());

        return repository.save(cuentaExistente);
    }

    @Override
    public void eliminar(Long id) {
        Cuenta cuentaEncontrada = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada con id " + id));
        repository.delete(cuentaEncontrada);
    }

    @Override
    public Cuenta encontrarPorNumeroCuenta(String numeroCuenta) {
        return repository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Cuenta no encontrada con número de cuenta: " + numeroCuenta
                        )
                );
    }

    @Override
    public List<Cuenta> buscarCuentasConMovimientosPorRangoFechas(Long clienteId, LocalDate fechaInicial, LocalDate fechaFinal) {

        LocalDateTime parametroFechaInicial = fechaInicial.atStartOfDay();
        LocalDateTime parametroFechaFinal = fechaFinal.atTime(23, 59, 59);

        List<Cuenta> cuentas = repository.buscarCuentasConMovimientosPorRangoFechas(clienteId, parametroFechaInicial, parametroFechaFinal);
        if (cuentas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontraron cuentas para el cliente con id " + clienteId);
        }
        return cuentas;
    }

    private Cuenta dtoToEntity(CuentaDTO dto) {
        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta(dto.numeroCuenta());
        cuenta.setTipoCuenta(dto.tipoCuenta());
        cuenta.setSaldoInicial(dto.saldoInicial());
        cuenta.setEstado(dto.estado());
        cuenta.setClienteId(dto.clienteId());

        return cuenta;
    }

}

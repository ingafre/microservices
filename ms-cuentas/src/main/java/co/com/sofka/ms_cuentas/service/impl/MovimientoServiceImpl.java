package co.com.sofka.ms_cuentas.service.impl;

import co.com.sofka.ms_cuentas.dto.MovimientoDTO;
import co.com.sofka.ms_cuentas.exception.SaldoNoDisponibleException;
import co.com.sofka.ms_cuentas.model.Cuenta;
import co.com.sofka.ms_cuentas.model.Movimiento;
import co.com.sofka.ms_cuentas.model.TipoMovimiento;
import co.com.sofka.ms_cuentas.repository.MovimientoRepository;
import co.com.sofka.ms_cuentas.service.CuentaService;
import co.com.sofka.ms_cuentas.service.MovimientoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
@Slf4j
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository repository;
    private final CuentaService cuentaService;

    @Override
    public Movimiento crear(MovimientoDTO dto) {

        Cuenta cuenta = cuentaService.encontrarPorNumeroCuenta(dto.numeroCuenta());

        List<Movimiento> movimientosDeLaCuenta = listarPorIdDeCuenta(cuenta.getId());

        TipoMovimiento tipoMovimiento = TipoMovimiento.valueOf(dto.tipoMovimiento());

        BigDecimal saldoAnterior = movimientosDeLaCuenta.isEmpty()
                ? cuenta.getSaldoInicial()
                : movimientosDeLaCuenta.get(movimientosDeLaCuenta.size() - 1).getSaldo();

        BigDecimal nuevoSaldo;
        if (tipoMovimiento == TipoMovimiento.DEPOSITO) {
            nuevoSaldo = saldoAnterior.add(dto.valorMovimiento());
        } else { // RETIRO
            if (dto.valorMovimiento().compareTo(saldoAnterior) > 0) {
                throw new SaldoNoDisponibleException(saldoAnterior, dto.valorMovimiento());
            }
            nuevoSaldo = saldoAnterior.subtract(dto.valorMovimiento());
        }

        Movimiento movimiento = new Movimiento();
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setTipoMovimiento(tipoMovimiento);
        movimiento.setValor(dto.valorMovimiento());
        movimiento.setSaldo(nuevoSaldo);
        movimiento.setCuenta(cuenta);

        log.info("Creando movimiento {} para la cuenta {} con saldo {}", tipoMovimiento, cuenta.getNumeroCuenta(), nuevoSaldo);

        return repository.save(movimiento);
    }

    @Override
    public List<Movimiento> listar() {
        return repository.findAll()
                .stream()
                .sorted(Comparator.comparing(Movimiento::getId))
                .toList();
    }

    @Override
    public Movimiento obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimiento no encontrado con id " + id));
    }

    @Override
    public Movimiento actualizar(MovimientoDTO dto, Long id) {
        Movimiento movimiento = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimiento no encontrado con id " + id));

        movimiento.setFecha(LocalDateTime.now());

        movimiento.setTipoMovimiento(TipoMovimiento.valueOf(dto.tipoMovimiento()));
        movimiento.setValor(dto.valorMovimiento());

        BigDecimal saldoActual = movimiento.getSaldo();
        BigDecimal saldoResultante = saldoActual.add(dto.valorMovimiento());
        if (saldoResultante.compareTo(BigDecimal.ZERO) < -1) {
            throw new SaldoNoDisponibleException(saldoActual, dto.valorMovimiento());
        }
        movimiento.setSaldo(saldoResultante);

        return movimiento;
    }

    @Override
    public void eliminar(Long id) {

        Movimiento movimiento = obtenerPorId(id);

        if (movimiento != null && movimiento.getCuenta() != null) {
            Cuenta cuenta = cuentaService.encontrarPorNumeroCuenta(movimiento.getCuenta().getNumeroCuenta());
            List<Movimiento> movimientosDeLaCuenta = listarPorIdDeCuenta(cuenta.getId());

            if (!movimientosDeLaCuenta.isEmpty()) {
                Movimiento ultimoMovimiento = movimientosDeLaCuenta.get(movimientosDeLaCuenta.size() - 1);
                if (Objects.equals(id, ultimoMovimiento.getId())) {
                    repository.deleteById(id);
                } else {
                    throw new RuntimeException("No se puede eliminar un registro que no es el ultimo, ya que alteraria todo el historial");
                }
            } else {
                throw new RuntimeException("No existen movimientos");
            }
        } else {
            throw new RuntimeException("No existe el movimiento con id" + id);
        }
    }

    @Override
    public List<Movimiento> listarPorIdDeCuenta(Long id) {
        return repository.findByCuentaId(id)
                .stream()
                .sorted(Comparator.comparing(Movimiento::getId))
                .toList();
    }

    private Movimiento dtoToEntity(MovimientoDTO dto) {
        Movimiento movimiento = new Movimiento();
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setTipoMovimiento(TipoMovimiento.valueOf(dto.tipoMovimiento()));
        movimiento.setValor(dto.valorMovimiento());
        return movimiento;
    }

}

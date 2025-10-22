package co.com.sofka.ms_cuentas.service;

import co.com.sofka.ms_cuentas.dto.MovimientoDTO;
import co.com.sofka.ms_cuentas.model.Movimiento;

import java.util.List;

public interface MovimientoService {

    Movimiento crear(MovimientoDTO dto);
    List<Movimiento> listar();
    Movimiento obtenerPorId(Long id);
    Movimiento actualizar(MovimientoDTO dto, Long id);
    void eliminar(Long id);
    List<Movimiento> listarPorIdDeCuenta(Long id);

}

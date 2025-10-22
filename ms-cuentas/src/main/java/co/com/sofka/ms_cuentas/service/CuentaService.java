package co.com.sofka.ms_cuentas.service;

import co.com.sofka.ms_cuentas.dto.CuentaDTO;
import co.com.sofka.ms_cuentas.model.Cuenta;

import java.time.LocalDate;
import java.util.List;

public interface CuentaService {

    Cuenta crear(CuentaDTO dto);

    List<Cuenta> listar();

    Cuenta obtenerPorId(Long id);

    Cuenta actualizar(CuentaDTO dto, Long id);

    void eliminar(Long id);

    Cuenta encontrarPorNumeroCuenta(String numeroCuenta);

    List<Cuenta> buscarCuentasConMovimientosPorRangoFechas(Long clienteId, LocalDate fechaInicial, LocalDate fechaFinal);

}

package co.com.sofka.ms_cuentas.service;

import co.com.sofka.ms_cuentas.dto.ReporteDTO;

import java.time.LocalDate;
import java.util.List;

public interface ReporteService {

    List<ReporteDTO> generarReporte(Long clienteId, LocalDate fechaInicio, LocalDate fechaFin);
}

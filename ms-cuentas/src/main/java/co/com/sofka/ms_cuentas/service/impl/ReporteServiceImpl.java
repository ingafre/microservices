package co.com.sofka.ms_cuentas.service.impl;

import co.com.sofka.ms_cuentas.dto.ReporteDTO;
import co.com.sofka.ms_cuentas.model.ClienteSnapshot;
import co.com.sofka.ms_cuentas.model.Cuenta;
import co.com.sofka.ms_cuentas.model.Movimiento;
import co.com.sofka.ms_cuentas.service.ClienteSnapshotService;
import co.com.sofka.ms_cuentas.service.CuentaService;
import co.com.sofka.ms_cuentas.service.ReporteService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class ReporteServiceImpl implements ReporteService {

    private final CuentaService cuentaService;

    private final ClienteSnapshotService clienteSnapshotService;

    @Override
    public List<ReporteDTO> generarReporte(Long clienteId, LocalDate fechaInicio, LocalDate fechaFin) {

        List<Cuenta> cuentas = cuentaService.buscarCuentasConMovimientosPorRangoFechas(clienteId, fechaInicio, fechaFin);

        List<Long> cuentaIds = cuentas.stream().map(Cuenta::getId).toList();
        List<ClienteSnapshot> clientes = clienteSnapshotService.obtenerPorIds(cuentaIds);
        Map<Long, ClienteSnapshot> mapCliente = clientes.stream().collect(Collectors.toMap(ClienteSnapshot::getId, Function.identity()));


        List<ReporteDTO> datos = new ArrayList<>();

        for (Cuenta cuenta : cuentas) {
            String cliente = mapCliente.get(cuenta.getClienteId()).getNombre();
            if (!cuenta.getMovimientos().isEmpty()) {
                ReporteDTO reporteDTO;
                for (Movimiento movimiento : cuenta.getMovimientos()) {
                    reporteDTO = new ReporteDTO();
                    reporteDTO.setFecha(LocalDate.from(movimiento.getFecha()));
                    reporteDTO.setCliente(cliente);
                    reporteDTO.setNumeroCuenta(cuenta.getNumeroCuenta());
                    reporteDTO.setTipo(cuenta.getTipoCuenta());
                    reporteDTO.setSaldoInicial(cuenta.getSaldoInicial());
                    reporteDTO.setEstado(cuenta.getEstado());
                    reporteDTO.setMovimiento(movimiento.getValor());
                    reporteDTO.setSaldoDisponible(movimiento.getSaldo());

                    datos.add(reporteDTO);
                    System.out.println("ReporteDTO: " + reporteDTO);
                }
            }
        }

        return datos;
    }
}

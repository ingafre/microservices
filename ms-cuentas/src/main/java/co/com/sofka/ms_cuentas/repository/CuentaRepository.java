package co.com.sofka.ms_cuentas.repository;

import co.com.sofka.ms_cuentas.model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);

    @Query("""
            SELECT DISTINCT c
            FROM Cuenta c
            JOIN FETCH c.movimientos m
            WHERE c.clienteId = :clienteId
            AND m.fecha BETWEEN :fechaInicial AND :fechaFinal
            ORDER BY m.fecha DESC
            """)
    List<Cuenta> buscarCuentasConMovimientosPorRangoFechas(
            @Param("clienteId") Long clienteId,
            @Param("fechaInicial") LocalDateTime fechaInicial,
            @Param("fechaFinal") LocalDateTime fechaFinal);

}

package co.com.sofka.ms_cuentas.exception;

import java.math.BigDecimal;

public class SaldoNoDisponibleException extends RuntimeException {
    public SaldoNoDisponibleException(String message) {
        super(message);
    }

    public SaldoNoDisponibleException(BigDecimal saldoActual, BigDecimal valorRetiro) {
        super(String.format("Saldo insuficiente. Saldo actual: %.2f, intento de retiro: %.2f", saldoActual, valorRetiro));
    }


}

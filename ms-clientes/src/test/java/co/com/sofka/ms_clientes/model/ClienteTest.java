package co.com.sofka.ms_clientes.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ClienteTest {

    @Test
    void shouldCreateClienteWithPersonaData() {
        // Arrange: crear un cliente que hereda atributos de Persona
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("José Lema");
        cliente.setGenero("MASCULINO");
        cliente.setEdad(30);
        cliente.setIdentificacion("1710001001");
        cliente.setDireccion("Otavalo sn y principal");
        cliente.setTelefono("098254785");
        cliente.setContrasena("1234");
        cliente.setEstado(true);

        // Act & Assert: verificar todos los campos
        assertThat(cliente).isNotNull();
        assertThat(cliente.getId()).isEqualTo(1L);
        assertThat(cliente.getNombre()).isEqualTo("José Lema");
        assertThat(cliente.getGenero()).isEqualTo("MASCULINO");
        assertThat(cliente.getEdad()).isEqualTo(30);
        assertThat(cliente.getIdentificacion()).isEqualTo("1710001001");
        assertThat(cliente.getDireccion()).isEqualTo("Otavalo sn y principal");
        assertThat(cliente.getTelefono()).isEqualTo("098254785");
        assertThat(cliente.getContrasena()).isEqualTo("1234");
        assertThat(cliente.getEstado()).isTrue();
    }

    @Test
    void shouldUpdateClienteEstado() {
        // Arrange
        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Osorio");
        cliente.setEstado(true);

        // Act
        cliente.setEstado(false);

        // Assert
        assertThat(cliente.getEstado()).isFalse();
    }
}

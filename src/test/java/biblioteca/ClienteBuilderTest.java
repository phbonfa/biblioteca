package biblioteca;

import biblioteca.cliente.Cliente;
import biblioteca.cliente.ClienteBuilder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteBuilderTest {

    @Test
    void deveConstruirClienteValido() {
        Cliente cliente = new ClienteBuilder()
                .setMatricula(123)
                .setNome("Ana Paula")
                .setEmail("ana@ufjf.br")
                .setSaldoDevedor(10.0f)
                .setTotalGasto(50.0f)
                .build();

        assertEquals(123, cliente.getMatricula());
        assertEquals("Ana Paula", cliente.getNome());
        assertEquals("ana@ufjf.br", cliente.getEmail());
        assertEquals(10.0f, cliente.getSaldoDevedor(), 0.01f);
        assertEquals(50.0f, cliente.getTotalGasto(), 0.01f);
    }

    @Test
    void deveRetornarExcecaoParaMatriculaInvalida() {
        try {
            new ClienteBuilder()
                    .setMatricula(0)
                    .setNome("Ana Paula")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Matrícula inválida", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaNomeObrigatorio() {
        try {
            new ClienteBuilder()
                    .setMatricula(123)
                    .setNome("")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome obrigatório", e.getMessage());
        }
    }
}

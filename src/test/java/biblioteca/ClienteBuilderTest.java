package biblioteca;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteBuilderTest {

    @Test
    void deveRetornarExcecaoParaClienteSemMatricula() {
        try {
            ClienteBuilder builder = new ClienteBuilder();
            builder.setNome("Carlos").build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Matrícula inválida", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaClienteSemNome() {
        try {
            ClienteBuilder builder = new ClienteBuilder();
            builder.setMatricula(202).build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome obrigatório", e.getMessage());
        }
    }

    @Test
    void deveRetornarClienteValido() {
        Cliente cliente = new ClienteBuilder()
                .setMatricula(202)
                .setNome("Carlos Souza")
                .setEmail("carlos@ufjf.br")
                .setSaldoDevedor(10.0f)
                .setTotalGasto(150.0f)
                .build();

        assertNotNull(cliente);
        assertEquals(202, cliente.getMatricula());
        assertEquals("Carlos Souza", cliente.getNome());
    }
}

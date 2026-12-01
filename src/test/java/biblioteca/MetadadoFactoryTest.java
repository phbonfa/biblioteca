package biblioteca;

import biblioteca.acervo.MetadadoCompartilhado;
import biblioteca.acervo.MetadadoFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MetadadoFactoryTest {

    @BeforeEach
    void setUp() {
        MetadadoFactory.limparPool();
    }

    @Test
    void deveCompartilharMesmaInstanciaDeMetadado() {
        MetadadoCompartilhado m1 = MetadadoFactory.getMetadado("Fantasia", "Rocco");
        MetadadoCompartilhado m2 = MetadadoFactory.getMetadado("Fantasia", "Rocco");
        MetadadoCompartilhado m3 = MetadadoFactory.getMetadado("Terror", "Suma");

        assertSame(m1, m2);
        assertNotSame(m1, m3);
        assertEquals(2, MetadadoFactory.getTotalMetadados());
    }
}

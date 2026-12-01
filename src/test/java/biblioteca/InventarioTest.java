package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    private LivroFisico livro1;
    private LivroDigital livro2;
    private LivroDigital livro3;

    @BeforeEach
    void setUp() {
        MetadadoCompartilhado meta = MetadadoFactory.getMetadado("Computação", "O'Reilly");

        livro1 = new LivroFisico(1, "Algoritmos", "Cormen", 200.0f, 300.0f, meta);
        livro1.disponibilizar();

        livro2 = new LivroDigital(2, "Estruturas de Dados", "Nivio Ziviani", 0.0f, 0.0f, meta);
        livro2.disponibilizar();

        livro3 = new LivroDigital(3, "Sistemas Operacionais", "Tanenbaum", 90.0f, 120.0f, meta);
        // livro3 permanece Cadastrado (não disponível)
    }

    @Test
    void deveContarTotalELivrosDisponiveisViaIterator() {
        Inventario inventario = new Inventario(Arrays.asList(livro1, livro2, livro3));

        assertEquals(3, inventario.contarTotalLivros());
        assertEquals(2, inventario.contarLivrosDisponiveis());
    }

    @Test
    void deveFiltrarApenasLivrosDigitaisDisponiveis() {
        Inventario inventario = new Inventario(Arrays.asList(livro1, livro2, livro3));
        List<LivroDigital> digitaisDisponiveis = inventario.listarLivrosDigitaisDisponiveis();

        assertEquals(1, digitaisDisponiveis.size());
        assertEquals("Estruturas de Dados", digitaisDisponiveis.get(0).getTitulo());
    }
}

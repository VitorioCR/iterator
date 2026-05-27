package padroes.iterator.aeroporto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o padrão Iterator aplicado ao tema de Aeroporto.
 */
@DisplayName("Padrão Iterator – Aeroporto")
class AeroportoIteratorTest {

    // -----------------------------------------------------------------------
    // Fixtures
    // -----------------------------------------------------------------------

    private Voo vooAtivo1;
    private Voo vooAtivo2;
    private Voo vooCancelado;

    @BeforeEach
    void setUp() {
        vooAtivo1    = new Voo("LA3456", "GRU", "GIG", true);
        vooAtivo2    = new Voo("G31234", "GRU", "BSB", true);
        vooCancelado = new Voo("AD5678", "GRU", "GIG", false);
    }

    // -----------------------------------------------------------------------
    // Testes de Voo
    // -----------------------------------------------------------------------

    @Nested
    @DisplayName("Voo")
    class VooTest {

        @Test
        @DisplayName("deve criar voo com atributos corretos")
        void deveCriarVooComAtributosCorretos() {
            assertEquals("LA3456", vooAtivo1.getCodigo());
            assertEquals("GRU",    vooAtivo1.getOrigem());
            assertEquals("GIG",    vooAtivo1.getDestino());
            assertTrue(vooAtivo1.isAtivo());
        }

        @Test
        @DisplayName("deve alterar status do voo para cancelado")
        void deveAlterarStatusParaCancelado() {
            vooAtivo1.setAtivo(false);
            assertFalse(vooAtivo1.isAtivo());
        }

        @Test
        @DisplayName("deve alterar destino do voo")
        void deveAlterarDestino() {
            vooAtivo1.setDestino("FOR");
            assertEquals("FOR", vooAtivo1.getDestino());
        }

        @Test
        @DisplayName("toString deve conter código e destino")
        void toStringDeveConterCodigoEDestino() {
            String texto = vooAtivo1.toString();
            assertTrue(texto.contains("LA3456"));
            assertTrue(texto.contains("GIG"));
        }
    }

    // -----------------------------------------------------------------------
    // Testes de Aeroporto (Iterable)
    // -----------------------------------------------------------------------

    @Nested
    @DisplayName("Aeroporto – Iterator")
    class AeroportoTest {

        @Test
        @DisplayName("deve iterar sobre todos os voos usando for-each")
        void deveIterarSobreTodosOsVoosComForEach() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2, vooCancelado);

            int contador = 0;
            for (Voo voo : aeroporto) {
                assertNotNull(voo);
                contador++;
            }
            assertEquals(3, contador);
        }

        @Test
        @DisplayName("deve iterar usando Iterator explícito")
        void deveIterarComIteratorExplicito() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooCancelado);

            Iterator<Voo> it = aeroporto.iterator();
            assertTrue(it.hasNext());
            assertEquals("LA3456", it.next().getCodigo());
            assertTrue(it.hasNext());
            assertEquals("AD5678", it.next().getCodigo());
            assertFalse(it.hasNext());
        }

        @Test
        @DisplayName("aeroporto sem voos deve retornar iterador sem elementos")
        void aeroportoVazioDeveRetornarIteradorVazio() {
            Aeroporto aeroporto = new Aeroporto();
            Iterator<Voo> it = aeroporto.iterator();
            assertFalse(it.hasNext());
        }

        @Test
        @DisplayName("iterador deve lançar exceção ao chamar next() sem elementos")
        void iteradorDeveLancarExcecaoSemElementos() {
            Aeroporto aeroporto = new Aeroporto();
            Iterator<Voo> it = aeroporto.iterator();
            assertThrows(NoSuchElementException.class, it::next);
        }

        @Test
        @DisplayName("deve preservar a ordem de inserção dos voos")
        void devePreservarOrdemDeInsercao() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2, vooCancelado);
            Iterator<Voo> it = aeroporto.iterator();

            assertEquals("LA3456", it.next().getCodigo());
            assertEquals("G31234", it.next().getCodigo());
            assertEquals("AD5678", it.next().getCodigo());
        }
    }

    // -----------------------------------------------------------------------
    // Testes de Estatisticas
    // -----------------------------------------------------------------------

    @Nested
    @DisplayName("Estatisticas")
    class EstatisticasTest {

        @Test
        @DisplayName("deve contar corretamente o total de voos")
        void deveContarTotalDeVoos() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2, vooCancelado);
            assertEquals(3, Estatisticas.contarTotalVoos(aeroporto));
        }

        @Test
        @DisplayName("deve contar zero voos em aeroporto vazio")
        void deveContarZeroVoosEmAeroportoVazio() {
            Aeroporto aeroporto = new Aeroporto();
            assertEquals(0, Estatisticas.contarTotalVoos(aeroporto));
        }

        @Test
        @DisplayName("deve contar apenas voos ativos")
        void deveContarApenasVoosAtivos() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2, vooCancelado);
            assertEquals(2, Estatisticas.contarVoosAtivos(aeroporto));
        }

        @Test
        @DisplayName("deve retornar zero quando todos os voos estão cancelados")
        void deveRetornarZeroQuandoTodosCancelados() {
            Voo cancelado1 = new Voo("XX0001", "CGH", "REC", false);
            Voo cancelado2 = new Voo("XX0002", "CGH", "SSA", false);
            Aeroporto aeroporto = new Aeroporto(cancelado1, cancelado2);
            assertEquals(0, Estatisticas.contarVoosAtivos(aeroporto));
        }

        @Test
        @DisplayName("deve retornar total quando todos os voos estão ativos")
        void deveRetornarTotalQuandoTodosAtivos() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2);
            assertEquals(2, Estatisticas.contarVoosAtivos(aeroporto));
        }

        @Test
        @DisplayName("deve contar voos por destino ignorando case")
        void deveContarVoosPorDestino() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooCancelado, vooAtivo2);
            // vooAtivo1 e vooCancelado vão para GIG
            assertEquals(2, Estatisticas.contarVoosPorDestino(aeroporto, "GIG"));
            assertEquals(2, Estatisticas.contarVoosPorDestino(aeroporto, "gig")); // case-insensitive
        }

        @Test
        @DisplayName("deve retornar zero para destino inexistente")
        void deveRetornarZeroParaDestinoInexistente() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2);
            assertEquals(0, Estatisticas.contarVoosPorDestino(aeroporto, "MIA"));
        }

        @Test
        @DisplayName("contarVoosAtivos e contarTotalVoos devem ser iguais quando todos ativos")
        void ativosETotalDevemSerIguaisQuandoTodosAtivos() {
            Aeroporto aeroporto = new Aeroporto(vooAtivo1, vooAtivo2);
            assertEquals(
                Estatisticas.contarTotalVoos(aeroporto),
                Estatisticas.contarVoosAtivos(aeroporto)
            );
        }
    }
}

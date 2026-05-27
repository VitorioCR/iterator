package padroes.iterator.aeroporto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * Representa um aeroporto que agrupa uma coleção de {@link Voo}s.
 * <p>
 * Implementa {@link Iterable} para permitir a iteração sobre os voos
 * usando o padrão de projeto <strong>Iterator</strong>.
 *
 * <p>Exemplo de uso:
 * <pre>{@code
 * Aeroporto gru = new Aeroporto(
 *     new Voo("LA3456", "GRU", "GIG", true),
 *     new Voo("G31234", "GRU", "BSB", false)
 * );
 *
 * for (Voo voo : gru) {
 *     System.out.println(voo);
 * }
 * }</pre>
 */
public class Aeroporto implements Iterable<Voo> {

    private List<Voo> voos = new ArrayList<>();

    /**
     * Cria um aeroporto com uma lista inicial de voos.
     *
     * @param voos voos a serem cadastrados no aeroporto
     */
    public Aeroporto(Voo... voos) {
        this.voos = Arrays.asList(voos);
    }

    /**
     * Retorna um iterador sobre os voos do aeroporto.
     *
     * @return iterador de {@link Voo}
     */
    @Override
    public Iterator<Voo> iterator() {
        return voos.iterator();
    }
}

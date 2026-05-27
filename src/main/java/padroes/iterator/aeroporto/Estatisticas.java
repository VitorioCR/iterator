package padroes.iterator.aeroporto;

import java.util.Iterator;

/**
 * Serviço utilitário para calcular estatísticas dos voos de um {@link Aeroporto}.
 * <p>
 * Demonstra o uso do padrão <strong>Iterator</strong> de duas formas:
 * <ul>
 *   <li>Via <em>for-each</em> (internamente usa {@link Iterable})</li>
 *   <li>Via {@link Iterator} explícito</li>
 * </ul>
 */
public class Estatisticas {

    private Estatisticas() {
        // Classe utilitária — não instanciável
    }

    /**
     * Conta quantos voos estão ativos (não cancelados) em um aeroporto.
     * <p>
     * Utiliza o <em>for-each</em> que internamente invoca {@link Aeroporto#iterator()}.
     *
     * @param aeroporto aeroporto a ser analisado
     * @return quantidade de voos ativos
     */
    public static Integer contarVoosAtivos(Aeroporto aeroporto) {
        int quantidade = 0;
        for (Voo voo : aeroporto) {
            if (voo.isAtivo()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    /**
     * Conta o total de voos cadastrados em um aeroporto.
     * <p>
     * Utiliza o {@link Iterator} explicitamente para demonstrar o padrão.
     *
     * @param aeroporto aeroporto a ser analisado
     * @return total de voos
     */
    public static Integer contarTotalVoos(Aeroporto aeroporto) {
        int quantidade = 0;
        for (Iterator<Voo> it = aeroporto.iterator(); it.hasNext(); ) {
            quantidade++;
            it.next();
        }
        return quantidade;
    }

    /**
     * Conta quantos voos têm um determinado destino.
     *
     * @param aeroporto aeroporto a ser analisado
     * @param destino   código IATA do aeroporto de destino (ex.: "GIG")
     * @return quantidade de voos com o destino informado
     */
    public static Integer contarVoosPorDestino(Aeroporto aeroporto, String destino) {
        int quantidade = 0;
        for (Voo voo : aeroporto) {
            if (destino.equalsIgnoreCase(voo.getDestino())) {
                quantidade++;
            }
        }
        return quantidade;
    }
}

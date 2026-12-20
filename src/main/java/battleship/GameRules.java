// 129854 - Guilherme
// Ficha 3 (2B, passo 4): violacao provocada de proposito da convencao de nomes de constantes.
package battleship;

/**
 * Constantes com as regras gerais do jogo da Batalha Naval.
 * <p>
 * Classe utilitária: não pode ser instanciada nem estendida.
 */
public final class GameRules {
    /**
     * Número máximo de navios que uma frota pode ter.
     */
    public static final int MAX_SHIPS = 11;

    /**
     * Construtor privado para impedir a criação de instâncias.
     */
    private GameRules() {
    }
}

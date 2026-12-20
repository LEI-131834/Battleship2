/**
 * Servidor REST que permite jogar a Batalha Naval através de pedidos HTTP,
 * por exemplo contra um oponente controlado por um LLM.
 * <p>
 * Inclui o ponto de entrada da aplicação ({@link restserver.BattleshipServer}),
 * o controlador dos pedidos ({@link restserver.GameController}), a gestão das
 * sessões de jogo ({@link restserver.GameRegistry} e {@link restserver.GameSession})
 * e a estratégia de tiro do oponente automático ({@link restserver.AiShotStrategy}).
 */
package restserver;

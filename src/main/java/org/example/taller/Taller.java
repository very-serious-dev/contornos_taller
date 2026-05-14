package org.example.taller;

import java.util.List;

public interface Taller {
    /**
     * @return Número de pedido
     */
    int facerPedidoAlmacen(int numItems, TipoProduto tipo);

    List<Integer> obterPedidosPendentes();

    void recibirProdutosDePedido(int numPedido) throws NumPedidoInvalido;

    // A cantidad no taller está ligada ao obxecto Taller
    // Non hai unha base de datos real detrás da interface Taller
    // Cada vez que se instancia un novo "Taller", o stock
    // do taller estará baleiro ata que se fagan e recepcionen
    // pedidos do almacén
    int obterCantidadeNoTaller(TipoProduto tipo);

    /**
     * @return true se se fixo con éxito
     */
    boolean facerRecambioRodas(String matricula);

    /**
     * @return true se se fixo con éxito
     */
    boolean facerRecambioAceite(String matricula, int litrosNecesarios);
}

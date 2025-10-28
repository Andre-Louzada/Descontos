/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antigo;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author André
 */

public class CalculadoraTaxaDeDescontoEntregaService {
    private final List<IFormaDescontoTaxaEntrega> metodosDeDesconto;

    public CalculadoraTaxaDeDescontoEntregaService(){
        this.metodosDeDesconto = new ArrayList<>();
        this.metodosDeDesconto.add(new FormaDescontoTaxaPorBairro());
        this.metodosDeDesconto.add(new FormaDescontoPorTipoCliente()); // alterar nome da classe
        this.metodosDeDesconto.add(new FormaDescontoTipoItem());
        this.metodosDeDesconto.add(new FormaDescontoValorPedido());
        
    }
    
    public CalculadoraTaxaDeDescontoEntregaService(List<IFormaDescontoTaxaEntrega> metodosDeDesconto) {
        this.metodosDeDesconto = metodosDeDesconto;
    }

    public List<CupomDescontoEntrega> calcularDescontos(Pedido pedido) {
        List<CupomDescontoEntrega> cuponsGerados = new ArrayList<>();
        for (IFormaDescontoTaxaEntrega metodo : this.metodosDeDesconto) {
            if (metodo.seAplica(pedido)){
                CupomDescontoEntrega cupom = metodo.calcularDesconto(pedido);
                if (cupom != null) {
                    cuponsGerados.add(cupom);
                }
            }
        }
        // CORRIGIR PARA RETORNAR A FORMA DE APLICAR O DESCONTO, E NAO A APLICACAO DO DESCONTO EM SI
        return cuponsGerados;
    }
}

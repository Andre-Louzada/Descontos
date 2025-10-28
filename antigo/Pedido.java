/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package antigo;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import data.*;
//importa java.util.Date;

public class Pedido {
    private double taxaEntrega = 10.00;
    private DataHora data; 
    private Cliente cliente;
    private List<Item> itens;
    private List<CupomDescontoEntrega> cuponsAplicados;
    private double descontoNaEntrega;

    private String codigoCupom;
    private boolean temCupomAplicado;
    private double percentualCupomAplicado;
    private double valorDoDesconto;

    
    public Pedido(LocalDate data,Cliente cliente){
        this.data = new DataHora();
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.cuponsAplicados = new ArrayList<>();
        this.descontoNaEntrega = 0.00;

        this.codigoCupom = null;
        this.temCupomAplicado = false;
        this.percentualCupomAplicado = 0;
        this.valorDoDesconto = 0.0;
    }
    public void adicionarItem(Item item){
        this.itens.add(item);
    }
    public double getValorPedido(){
        double valorPedido = 0.00;
        for(Item item : this.itens){
            valorPedido += item.getValorTotal();
        }
        return valorPedido;  
    }
    public Cliente getCliente(){
        return cliente;
    }
    public List<Item> getItens(){
        return itens;
    }
    public double getTaxaEntrega(){
        return taxaEntrega;
    }
    public void aplicarDescontoTaxaEntrega(CupomDescontoEntrega cupom){
        this.cuponsAplicados.add(cupom);
        double valorDesconto = cupom.getValorDesconto();
        this.descontoNaEntrega += valorDesconto;
        
        if(this.taxaEntrega > valorDesconto) this.taxaEntrega -= valorDesconto;
           
        else{
            this.taxaEntrega = 0;
            this.descontoNaEntrega = 10;
        }
    }
    public double getDescontoConcedidoNaEntrega(){
            return descontoNaEntrega;
    }
    public List<CupomDescontoEntrega> getCupomDescontoEntrega(){
       return cuponsAplicados;
    }
   @Override
    public String toString(){   
        double valorFinal = getValorPedido() - valorDoDesconto + taxaEntrega;

        return "\t\t\n--->Pedido: \n" +
                "Data: " + data + "\n" +
                "Cliente: " + cliente.getNome() + "\n" + 
                "Valor Itens: R$" + getValorPedido() + "\n" + 
                "Taxa Entrega: R$" + taxaEntrega + "\n" +
                "--- Descontos --- \n" +
                "Desconto Entrega: R$" + descontoNaEntrega + "\n" +
                "Cupom Produto: " + codigoCupom + " (" + percentualCupomAplicado + "%) \n" +
                "Desconto Produto: R$" + valorDoDesconto + "\n" +
                "--- Total --- \n" +
                "VALOR FINAL: R$" + valorFinal + "\n";
    }

    // public void setValorCupomAplicado(Desc desc){
    //     this.valorCupomAplicado = desc.getPercentualDesconto();
    // }

    public double getPercentualDescontoAplicado(){
        return this.percentualCupomAplicado;
    } // usado em desc
    
    public boolean getTemCupomAplicado(){
        return this.temCupomAplicado;
    }

    public void aplicarDesconto(Desc cupom) {
        
        this.codigoCupom = cupom.getCodigoCupom();
        this.percentualCupomAplicado = cupom.getPercentualDesconto();

        double valorTotalDoPedido = this.getValorPedido();
        this.valorDoDesconto = valorTotalDoPedido * (this.percentualCupomAplicado / 100.0);
    }    
}

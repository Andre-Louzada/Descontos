package antigo;
public interface ICuponsDeDesconto{
    public CupomDeDescontoPedido validarCupom(Pedido pedido);
    public boolean seAplica(Pedido pedido);

}
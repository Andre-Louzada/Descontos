package antigo;
import data.*;

public class Desc {
    
    private int percentualDesconto;
    private DataHora validade, abertura;
    private String codigoCupom;

    public Desc(String codigoCupom, int percentualDesconto, DataHora abertura, DataHora validade){
        this.codigoCupom = codigoCupom;
        this.percentualDesconto = percentualDesconto;
        this.validade = validade;
        this.abertura = abertura;
    }

    public boolean seAplica(Pedido pedido){
        DataHora agora = new DataHora();

        if (agora.EMaior(abertura) && validade.EMaior(agora)){
            if(pedido.getTemCupomAplicado())
                return (this.percentualDesconto > pedido.getPercentualDescontoAplicado());
            else return true;
        }
        else return false;
    }
    
    public int getPercentualDesconto(){
        return this.percentualDesconto;
    }

    public String getCodigoCupom() {
        return this.codigoCupom;
    }

    public void setPercentualDesconto(int novoPercentual) {
        this.percentualDesconto = novoPercentual;
    }

    public void setValidade(DataHora novaAbertura, DataHora novaValidade) {
        this.abertura = novaAbertura;
        this.validade = novaValidade;
    }
}


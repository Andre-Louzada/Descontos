
package antigo;
import java.util.List;
import java.util.ArrayList;
import data.DataHora;
/**
 *
 * @author André
 */

public class CalculadoraDeDescontoService {
    private List<Desc> cuponsDisponiveis;

    public CalculadoraDeDescontoService() {
        this.cuponsDisponiveis = new ArrayList<>();
    
        cuponsDisponiveis.add(new Desc("DESC10", 10,
            new DataHora(25, 10, 2025, 0, 0, 0),
            new DataHora(27, 10, 2025, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new Desc("DESC20", 20,
            new DataHora(1, 11, 2025, 0, 0, 0),
            new DataHora(5, 11, 2025, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new Desc("DESC30", 30,
        new DataHora(24,12,2025,0,0,0),
        new DataHora(24,12,2025,23,59,59)
        ));
        cuponsDisponiveis.add(new Desc("DIAPAI12", 12,
            new DataHora(9, 8, 2025, 0, 0, 0),
            new DataHora(10, 8, 2025, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new Desc("DIAMAE12", 12,
            new DataHora(10,05,2025,0,0,0),
            new DataHora(12,05,2025,23,59,59)
        ));
        cuponsDisponiveis.add(new Desc("NATAL10", 10,
            new DataHora(20,12,2025,0,0,0),
            new DataHora(26,12,2025,23,59,59)
        ));
        cuponsDisponiveis.add(new Desc("FESTA15",15 ,
            new DataHora(30,12,2025,0,0,0),
            new DataHora(01,01,2026,6,0,0)
        ));
        cuponsDisponiveis.add(new Desc("BLACK50",50 ,
            new DataHora(28,11,2025,0,0,0),
            new DataHora(22,11,2025,23,59,59)
        ));

        cuponsDisponiveis.add(new Desc( "TESTE", 10,
            new DataHora(25,10,2025,0,0,0),
            new DataHora(25,11,2025,0,0,0)
        ));
        
    }

    public Desc buscarCupom(String codigo) {
        for (Desc cupom : this.cuponsDisponiveis) {
            if (cupom.getCodigoCupom().equalsIgnoreCase(codigo)) {
                return cupom;
            }
        }
        return null; 
    }

    public void adicionarNovoCupom(String nome, int percentual, DataHora abertura, DataHora fechamento){
        cuponsDisponiveis.add( new Desc(nome, percentual, abertura, fechamento));
    }

    public void removerCupomExistente(String nome){
        cuponsDisponiveis.removeIf(
            cupom -> cupom.getCodigoCupom().equalsIgnoreCase(nome));
    }


    public boolean tentarAplicarCupom(String codigoCupom, Pedido pedido) {

    // vendo se o cupom existe
    Desc cupom = buscarCupom(codigoCupom);
        if (cupom == null) {
            System.out.println("Log Auditoria: Cupom '" + codigoCupom + "' não existe.");
            return false;
        }

        //verificando se o cupom pode ser utilizado, caso contrario informa o log
        if (cupom.seAplica(pedido)) {
            pedido.aplicarDesconto(cupom); 
            return true;

        } else {
            System.out.println("Log Auditoria: Cupom '" + codigoCupom + "' não aplicável (expirado ou percentual menor)."); // RNF 1.3
            return false;
        }
    }
    
}


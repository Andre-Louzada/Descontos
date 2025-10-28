package data;
import java.time.LocalDateTime;

public class DataHora{
    private Data estaData;
    private Hora estaHora;

    public DataHora(int dia, int mes, int ano, int hora, int minuto, int segundo){
        estaData = new Data();
        estaData.inicializaData(dia, mes, ano);
        estaHora = new Hora();
        estaHora.inicializaHora(hora, minuto, segundo);
    }
    
    public DataHora(){
        LocalDateTime agora = LocalDateTime.now();
        estaData = new Data();
        estaData.inicializaData(agora.getDayOfMonth(), agora.getMonthValue(), agora.getYear());

        estaHora = new Hora();
        estaHora.inicializaHora(agora.getHour(), agora.getMinute(), agora.getSecond());
    }

    public boolean EMaior(DataHora outra){
        if(estaData.getAno() > outra.estaData.getAno()) return true;
        if(estaData.getAno() < outra.estaData.getAno()) return false;
            
        
        if(estaData.getMes() > outra.estaData.getMes()) return true;
        if(estaData.getMes() < outra.estaData.getMes()) return false;

        if(estaData.getDia() > outra.estaData.getDia()) return true;
        if(estaData.getDia() < outra.estaData.getDia()) return false;
                        
        if(estaHora.getHora() > outra.estaHora.getHora()) return true;
        if(estaHora.getHora() < outra.estaHora.getHora()) return false;
                                
        if(estaHora.getMinuto() > outra.estaHora.getMinuto()) return true;
        if(estaHora.getMinuto() < outra.estaHora.getMinuto()) return false;
        return false;
    }
    @Override
    public String toString(){
        return estaData.toString()+ "  ||  "+ estaHora.toString();
    }
}

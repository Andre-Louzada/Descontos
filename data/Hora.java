package data;

public class Hora {
    private int hora, minuto, segundo;
    private final int s = 0;

    public void inicializaHora(int hora, int minuto, int segundo){
        if (horaEValida(hora, minuto, segundo))
        {
            this.hora = hora;
            this.minuto = minuto;
            this.segundo = segundo;
        }
        else{
            this.hora = 0;
            this.minuto = 0;
            this.segundo = 0;
        }
    }

    public void inicializaHora(int hora, int minuto){
        
        if (horaEValida(hora, minuto, s))
        {
            this.hora = hora;
            this.minuto = minuto;
        }
        else{
            this.hora = 0;
            this.minuto = 0;
        }
    }

    public int getHora(){
        return this.hora;
    }

    public int getMinuto(){
        return this.minuto;
    }

    public int getSegundo(){
        return this.segundo;
    }

    public boolean horaEValida(int hora, int minuto, int segundo){
        if (hora >= 0 && hora <= 23 &&
            minuto >= 0 && minuto <= 59 &&
            segundo >= 0 && segundo <= 59)
            return true;
        else
            return false;
    }
    @Override
    public String toString(){
        return getHora() + ":" + getMinuto() + ":" + getSegundo();
    }
}

package data;

public class Data {
    private int dia, mes;
    private int ano;


    public void inicializaData(int dia, int mes, int ano){
        if (dataEValida(dia, mes, ano))
        {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }
        else{
            this.dia = 0;
            this.mes = 0;
            this.ano = 0;
        }
    }

    public int getDia(){
        return this.dia;
    }

    public int getMes(){
        return this.mes;
    }

    public int getAno(){
        return this.ano;
    }

    public boolean dataEValida(int dia, int mes, int ano){
        if(ano<=0) return false;
        if(mes < 1 || mes > 12) return false;
        switch (mes) {
            case 2: 
            if(ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0){
                return( dia >= 1 && dia <= 29);}
            else return(dia >= 1 && dia <= 28);
                
            case 4:
            case 6:
            case 9:
            case 11:
                return (dia>=1 && dia<=30);
            default:
                return (dia >= 1 && dia <= 31);
        }
    }

    @Override
    public String toString(){
        return getDia() + "/" + getMes() + "/" + getAno();
    }
}

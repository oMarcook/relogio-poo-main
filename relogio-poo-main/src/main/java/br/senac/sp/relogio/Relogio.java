package br.senac.sp.relogio;

public class Relogio {
    private int minutos;
    private int segundos;
    private boolean regressivo;
    private boolean pausado;

    public Relogio(int minutos, int segundos) {
        this.minutos = minutos;
        this.segundos = segundos;
    }

    public void pausar(){
        pausado = true;
    }

    public void continuar(){
        pausado = false;
    }

    public void reverter(){
        regressivo = !regressivo;
    }

    public void setTempo(int minutos, int segundos){
        this.minutos = minutos;
        this.segundos = segundos;
    }

    public String getTempo(){
        return String.format("%02d:%02d", minutos, segundos);
    }

    public void tic(){
        if (pausado) return;

        if (regressivo){
            ticRegressivo();
            return;
        }

        ticProgressivo();

    }

    private void ticProgressivo() {
        segundos++;
        if (segundos == 60){
            segundos = 0;
            minutos++;
        }
    }

    private void ticRegressivo() {

        segundos--;
        if (segundos == -1){
            segundos = 59;
            minutos--;
        }

        pausado = minutos == 0 && segundos == 0;
    
    }
        
    
}

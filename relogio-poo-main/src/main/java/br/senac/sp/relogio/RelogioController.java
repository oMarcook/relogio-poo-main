package br.senac.sp.relogio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
public class RelogioController {

    private Relogio relogio = new Relogio(0, 0);

    @GetMapping("tic")
    public Relogio relogio() {
        relogio.tic();
        return relogio;
    }

    @GetMapping("continuar")
    public void start() {
        relogio.continuar();
    }

    @GetMapping("pausar")
    public void stop() {
        relogio.pausar();
    }

    @GetMapping("reverter")
    public void reverse() {
        relogio.reverter();
    }

    @PostMapping("tempo")
    public void setTempo(@RequestBody FormTempo formTempo) {
        relogio.setTempo(formTempo.minutos, formTempo.segundos);
    }

    public record FormTempo(int minutos, int segundos) {
    }
    
}

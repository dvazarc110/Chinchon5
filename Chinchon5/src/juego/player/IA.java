package juego.player;

import java.util.ArrayList;
import java.util.List;

import juego.deck.Carta;

public class IA extends Player {

    private final EvaluadorMano evaluador = new EvaluadorMano();

    public IA(String nombre) {
        super(nombre);
    }

    // ---------------------------
    // DECISIÓN DE DESCARTE
    // ---------------------------
    @Override
    public Carta elegirDescartar(int sel) {

        Carta peor = null;
        int peorValor = Integer.MAX_VALUE;
        List<Carta> simulacion = new ArrayList<>(mano);
        List<Carta> simulacion2;
        int valor = evaluador.evaluar(simulacion, this);
        
        if (valor < peorValor) {
        	peorValor = valor;
        	peor = evaluador.highercardwasteableposib(simulacion, this);
        }
        
        for (Carta c : mano) {
        	simulacion2 = new ArrayList<>(simulacion);
            simulacion2.remove(c);
            valor = evaluador.evaluar(simulacion2, this);

            if (valor > peorValor) {
            	peorValor = valor;
            	peor = evaluador.highercardwasteable(simulacion2, this);
            }
            
        }

        return peor;
    }

    // ---------------------------
    // DECISIÓN DE JUEGO
    // ---------------------------
    public boolean quiereRoboDescarte(Carta visible) {

        List<Carta> simulacion = new ArrayList<>(getMano());
        List<Carta> simulacion2;
        Carta peor = null;
        int valorActual, valorNuevo;
        int valorNuevoFinal = -100;
        simulacion.add(visible);

        valorActual = evaluador.evaluar(getMano(), this);
        valorNuevo = evaluador.evaluar(simulacion, this);
        if(valorNuevo > valorNuevoFinal) {
    		valorNuevoFinal = valorNuevo;
    		peor = evaluador.highercardwasteable(simulacion, this);
    	}
        
        if(peor == visible) {
        	return false;
        }else { 
        	return true;
        }
        
        /*for(Carta c : simulacion) {
        	simulacion2 = new ArrayList<>(simulacion);
        	simulacion2.remove(c);
        	valorNuevo = evaluador.evaluarposib(simulacion2, this);
        	if(valorNuevo > valorNuevoFinal) {
        		valorNuevoFinal = valorNuevo;
        	}
        }*/
    }

    // ---------------------------
    // DECISIÓN DE CIERRE
    // ---------------------------
    public boolean puedeCerrarRonda() {

        ResultadoCombinacion r = new CombinadorMano().analizar(mano, this);

        return r.puedeCerrar() || r.esChinchon();
    }
}

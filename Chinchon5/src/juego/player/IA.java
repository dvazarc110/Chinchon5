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
        List<Carta> aux;
        List<Carta> aux2;
        List<Carta> aux3;
        Carta peor = null;
        ResultadoCombinacion r;
        int valorActual, valorNuevo;
        int valorNuevoFinal = -100;
        boolean result = false;
        boolean check;
        simulacion.add(visible);
        r = new CombinadorMano().analizar(simulacion, this);
        
        if(r.getSobrantes().size() <= 5) {
        	for(List<Carta> combi : r.getCombinaciones()) {
        		if(combi.contains(visible)) {
        			result = true;
        		}
        	}
        }
        
        if(result == false) {
        	aux = new ArrayList<>(r.getSobrantes());
        	aux.remove(visible);
        	for(Carta c : aux) {
        		if(c.getValor() == visible.getValor()) {
        			result = true;
        		}else if(((c.getTipo().ordinal())-1 == visible.getTipo().ordinal()) || ((c.getTipo().ordinal())-2 == visible.getTipo().ordinal())) {
        			if(c.getPalo().equals(visible.getPalo())) {
        				result = true;
        			}
        		}else if(((c.getTipo().ordinal())+1 == visible.getTipo().ordinal()) || ((c.getTipo().ordinal())+2 == visible.getTipo().ordinal())) {
        			if(c.getPalo().equals(visible.getPalo())) {
        				result = true;
        			}
        		}
        	}
        }
        
        if(result == false) {
        	peor = evaluador.highercardwasteable(r.getSobrantes(), this);
        	if(peor == visible) {
        		return false;
        	}else {
        		aux = new ArrayList<>(r.getSobrantes());
        		aux2 = new ArrayList<>();
        		aux3 = new ArrayList<>();
            	aux.remove(peor);
            	do {
            		check = false;
            		
            		if(!(aux3.isEmpty())) {
            			peor = evaluador.highercardwasteable(aux, this);
            			if((peor != null) && (aux.size() > 1)) {
            				aux.remove(peor);
            			}
            			aux3 = new ArrayList<>();
            		}
            		
	            	for(Carta c : aux) {
	            		if(peor == visible) {
	            			return false;
	            		}else if(c.getValor() == peor.getValor()) {
	            			if(peor != c) {
	            				aux3.add(c);
	            			}
	            		}else if(((c.getTipo().ordinal())-1 == peor.getTipo().ordinal()) || ((c.getTipo().ordinal())-2 == peor.getTipo().ordinal())) {
	            			if(c.getPalo().equals(peor.getPalo())) {
	            				aux3.add(c);
	            			}
	            		}else if(((c.getTipo().ordinal())+1 == peor.getTipo().ordinal()) || ((c.getTipo().ordinal())+2 == peor.getTipo().ordinal())) {
	            			if(c.getPalo().equals(peor.getPalo())) {
	            				aux3.add(c);
	            			}
	            		}
	             	}
	            	
	            	if(aux3.isEmpty()) {
	            		check = true;
	            	}else {
	            		aux2.addAll(aux3);
	            	}
	            	
        		}while (!check);
            	
            	if(!(aux2.isEmpty())) {
            		if((visible.getValor()+2) <= peor.getValor()) {
            			result = true;
            		}else {
            			return false;
            		}
            	}
        	}
        }
        
        return result;
        
        /*valorActual = evaluador.evaluar(getMano(), this);
        valorNuevo = evaluador.evaluar(simulacion, this);
        if(valorNuevo > valorNuevoFinal) {
    		valorNuevoFinal = valorNuevo;
    		peor = evaluador.highercardwasteable(simulacion, this);
    	}
        
        if(peor == visible) {
        	return false;
        }else { 
        	return true;
        }*/
        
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

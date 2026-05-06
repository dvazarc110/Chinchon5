package juego.player;

import java.util.List;

import juego.deck.Carta;

public class EvaluadorMano {

    private final CombinadorMano combinador = new CombinadorMano();
    private final PosibCombinadorMano posibcombinador = new PosibCombinadorMano();

    public int evaluar(List<Carta> mano, IPlayer jugador) {

        ResultadoCombinacion r = combinador.analizar(mano, jugador);

        int puntosSobrantes = r.calcularPuntos();

        int bonusCombinaciones = r.getCombinaciones().size() * 10;

        int bonusChinchon = r.esChinchon() ? 100 : 0;

        return bonusCombinaciones + bonusChinchon - puntosSobrantes;
    }
    
    public int evaluarposib(List<Carta> mano, IPlayer jugador) {

        PosibResultadoCombinacion r = posibcombinador.analizar(mano, jugador);

        int puntosSobrantes = r.calcularPuntos();

        int bonusCombinaciones = r.getCombinaciones().size() * 10;

        int bonusChinchon = r.esChinchon() ? 100 : 0;

        return bonusCombinaciones + bonusChinchon - puntosSobrantes;
    }
    
    public Carta highercardwasteable(List<Carta> mano, IPlayer jugador) {
    	ResultadoCombinacion r = combinador.analizar(mano, jugador);
    	Carta wasteable = null;
        for(Carta c : r.getSobrantes()) {
        	if(wasteable == null) {
        		wasteable = c;
        	}else if(wasteable.getValor() < c.getValor()){
        		wasteable = c;
        	}
        }

        return wasteable;
    }
    
    public Carta highercardwasteableposib(List<Carta> mano, IPlayer jugador) {
    	ResultadoCombinacion r = combinador.analizar(mano, jugador);
    	PosibResultadoCombinacion pr = posibcombinador.analizar(r.getSobrantes(), jugador);
    	Carta wasteable = null;
        for(Carta c : pr.getSobrantes()) {
        	if(wasteable == null) {
        		wasteable = c;
        	}else if(wasteable.getValor() < c.getValor()){
        		wasteable = c;
        	}
        }

        return wasteable;
    }
}

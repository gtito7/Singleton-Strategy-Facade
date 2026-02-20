package one.digitalinnovation.gof;

import one.digitalinnovation.gof.facade.Facade;
import one.digitalinnovation.gof.singleton.SigletonHolder;
import one.digitalinnovation.gof.singleton.SigletonLazy;
import one.digitalinnovation.gof.singleton.SingletonHolder;
import one.digitalinnovation.gof.strategy.*;

public class Teste {

    public static <strategy> void main(String[] args) {

// Sigleton

        SigletonLazy lazy = SigletonLazy.getInstance();
        System.out.println(lazy);
        lazy = SigletonLazy.getInstance();
        System.out.println(lazy);

        SingletonHolder holder = SigletonHolder.getInstance();
        System.out.println(holder);
        holder = SigletonHolder.getInstance();
        System.out.println(holder);


// Strategy

        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setStrategy(normal);

        robo.mover();
        robo.mover();

        robo.setStrategy(defensivo);
        robo.mover();

        robo.setStrategy(agressivo);
        robo.mover();
        robo.mover();
        robo.mover();

// Facade

        Facade facade = new Facade();
            facade.migrarCliente("Tito", "24360020");



    }

}

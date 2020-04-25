package model.rules;

public interface VehicleRules {
    /*un metodo per gestirsi con le auto
      * un metodo per gestirsi con il semaforo
      * metodo per le auto smista le macchine tra categorie: se deve accelerare o se deve frenare
    */

    /* vedo posizione della macchina, scorro x (raggio di visuale), fino a vedere se c'è un'altra macchina*/
    /*per vedere se in pgni pair c'è o meno una macchina*/

        /*struttura strada vedo se c'è o meno una macchina*/

        /*3 casi in cui il ciclo si dovrebbe fermare:
         *      1. se trova una macchina
         *  2. se non trova nessuna macchina sul raggio di visione
         *  3. se la fine della strada è prima del ritrovamento di un'altra macchina
         */

        boolean roadSight();

        boolean carSight();

        boolean trafficLightSight();

}

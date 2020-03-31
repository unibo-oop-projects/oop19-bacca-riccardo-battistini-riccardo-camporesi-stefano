package view.utils;
/* creo i colori per le macchine(5 colori), coloti per il semaforo, sfondo e sfondo semaforo e strada*/
/*rosso , verde, giallo, grigio, arancione, viola, bianco, nero*/
/*assiocio a degli oggetti a delle immagini -> es: il semaforo ha 1 sfondo statico e i tre pallini dinamici*/
import java.awt.Color;

/**
 * 
 * Utility class for colors.
 *
 */

public final class ColorsUtils {

/**
 * color red.
 */
 public static final Color RED = new Color(255, 0, 0);
 /**
  * color green.
  */
 public static final Color GREEN = new Color(0, 255, 0);
 /**
  * color yellow.
  */
 public static final Color YELLOW = new Color(255, 255, 0);
 /**
  * color grey.
  */
 public static final Color GREY = new Color(128, 128, 128);
 /**
  * color orange.
  */
 public static final Color ORANGE = new Color(255, 129, 0);
 /**
  * color purple.
  */
 public static final Color PURPLE = new Color(128, 0, 128);
 /**
  * color white.
  */
 public static final Color WHITE = new Color(255, 255, 255);
 /**
  * color black.
  */
 public static final Color BLACK = new Color(0, 0, 0);
 
 private ColorsUtils() {
 
 }
}

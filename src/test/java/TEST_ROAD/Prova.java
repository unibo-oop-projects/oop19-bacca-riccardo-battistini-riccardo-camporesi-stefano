package TEST_ROAD;

public abstract  class Prova {
 public static int x;
 
 public Prova() {
     Prova.x=0;
 }
 
 public void increment() {
     this.x++;
 }
 
 public int getX() {
     return this.x;
 }
}

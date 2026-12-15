public class Guerreiro extends Personagem {

   private int forca;
   
   public Guerreiro(String nome, int nivel, int forca){
      super(nome, nivel, 60 + nivel * 10, 8);
      this.forca = forca;
   }

   public int getForca() {
      return forca;
   }

   // Dano do ataque específico da classe
   @Override
   public int calcularDano() {
      System.out.println(getNome() + " ataca com braveza!");
      return getNivel() * 2 + forca * 3;
   }

   @Override
   public String toString() { 
      return super.toString() +
      " | Força: " + forca;
   }
}
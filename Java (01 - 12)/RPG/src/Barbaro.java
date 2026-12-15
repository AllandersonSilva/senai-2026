public class Barbaro extends Personagem {

   private int furia;
   
   public Barbaro(String nome, int nivel, int furia){
      super(nome, nivel, 70 + nivel * 10, 4);
      this.furia = furia;
   }

   public int getFuria() {
      return furia;
   }

    // Dano do ataque específico da classe
    @Override
    public int calcularDano() {
    int danoBase = getNivel() * 2 + furia * 3;
      if(getVida() > (getVidaInicial() / 2)) {
            System.out.println(getNome() + " ataca ferozmente!");
      return danoBase;
      }
            System.out.println(getNome() + " ataca com toda sua fúria! (Dano dobrado)");
      return danoBase * 2;
      
    }

    @Override
    public String toString() { 
        return super.toString() +
        " | Fúria: " + furia;
   }
}
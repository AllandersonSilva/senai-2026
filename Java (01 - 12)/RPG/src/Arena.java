public class Arena {

    // Atributos
    // O vetor "lugares" guarda os personagens
    private Personagem[] lugares = new Personagem[10];
    private int DanoTotal = 0;
    private int derrotadosGuerreiro = 0, derrotadosMago = 0;

    // Métodos
    public int buscar (String nome){
        for (int i = 0; i < lugares.length; i++) {
            
            // se o índice for nulo ou se o nome tiver letras maiúsculas ou não, irá ser retornado o índice 
            if (lugares[i] != null && lugares[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        // Caso contrário, irá ser retornado um indice inexistente
        return -1;
    }

    // Criação de personagem
    public void cadastrar(Personagem personagem) {

        if (buscar(personagem.getNome()) != -1) {
            System.out.println("Personagem já cadastrado!");
            return;
        }
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
            lugares[i] = personagem;
                System.out.println("Personagem cadastrado!");
                return;
            }
        }
        System.out.println("Arena cheia!");
    }

    // 
    public void listar() {
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                System.out.println(lugares[i]);
            }
        }
    }

    // Sistema de ataque
    public void atacar (String atacante, String alvo){
        int indiceAlvo = buscar(alvo);
        int indiceAtacante = buscar(atacante);

        if (indiceAlvo == -1 || indiceAtacante == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }

        if (indiceAtacante == indiceAlvo) {
            System.out.println("Não se mate e lute pela vitória!");
        }

        Personagem pAtacante = lugares[indiceAtacante];
        Personagem pAlvo = lugares[indiceAlvo];

        if (pAtacante.getVida() <= 0){
            System.out.println("Derrota do atacante!");
        }
        
        if (pAlvo.getVida() <= 0) {
            System.out.println("Alvo derrotado!");
        }

        int vidaAntes = pAlvo.getVida();
        int dano = pAtacante.calcularDano();

        pAlvo.receberDano(dano);
        int vidaDepois = pAlvo.getVida();

        int danoReal = vidaAntes - vidaDepois;

        DanoTotal += danoReal;

        System.out.println(pAtacante.getNome()+ "ataca" +pAlvo.getNome());
        System.out.println("Esse ataque custou "+danoReal+" de vida!!");

        if (vidaAntes > 0 && vidaDepois == 0) {    
            if (pAlvo instanceof Guerreiro) {
                derrotadosGuerreiro++;
            }
        }
        else
        {
            derrotadosMago++;
        }
        System.out.println("O inimigo chora sua derrota em sangue.");
    }

    // Impressão de informações
    public void relatorio() {

        int guerreiros = 0;
        int magos = 0;

        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                if (lugares[i] instanceof Guerreiro) {
                    guerreiros++;
                } 
                else 
                {
                    magos++;
                }
            }
        }

        System.out.println("\n===== RELATÓRIO DA ARENA =====");

        System.out.println("Guerreiros cadastrados: " + guerreiros);
        System.out.println("Magos cadastrados: " + magos);

        System.out.println("Dano total causado: " + DanoTotal);

        System.out.println("Guerreiros derrotados: " +
                           derrotadosGuerreiro);

        System.out.println("Magos derrotados: " +
                           derrotadosMago);

        System.out.println("==============================");
    }
}
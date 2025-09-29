import java.util.ArrayList;

public class JogoDeCartas {
    public static void main(String[] args) {
        Baralho baralho = new Baralho();
        baralho.embaralhar();


        int numJogadores = 4;
        ArrayList<ArrayList<Carta>> maos = new ArrayList<>();

        for (int i = 0; i < numJogadores; i++) {
            maos.add(new ArrayList<>());
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < numJogadores; j++) {
                Carta carta = baralho.distribuirCarta();
                if (carta != null) {
                    maos.get(j).add(carta);
                }
            }
        }


        for (int i = 0; i < numJogadores; i++) {
            System.out.println("Mão do Jogador " + (i+1) + ":");
            for (Carta carta : maos.get(i)) {
                System.out.println(carta);
            }
            System.out.println();
        }
    }
}

package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays03 {
    static void main() {
        String [] nomes = new String[3];
        nomes[0] = "Ichigo";
        nomes[1] = "Sasuke";
        nomes[2] = "Toji";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}

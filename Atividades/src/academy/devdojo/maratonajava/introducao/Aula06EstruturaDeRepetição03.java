package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepetição03 {
    //imprima os primeiros 25 números de uma dado valor. Por Exemplo, 50
    static void main() {

        int valorMax = 50;
        for (int i = 0; i <= valorMax; i++) {
            if (i > 25) {
                break;
            }
            System.out.println(i);
        }
    }
}
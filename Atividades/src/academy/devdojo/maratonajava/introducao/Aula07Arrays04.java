package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays04 {
    static void main() {
        int[] numeros= new int[3];
        int[] numeros2= {1,2,3,4,5};
        int[] numeros3= {5,4,3,2,1};

        for (int i = 0; i < numeros3.length; i++) {
            System.out.println(numeros2[i]);
        }
        for(int num:numeros3){
            System.out.println(num);
        }
    }
}

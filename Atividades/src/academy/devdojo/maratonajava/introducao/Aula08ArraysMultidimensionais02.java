package academy.devdojo.maratonajava.introducao;

public class Aula08ArraysMultidimensionais02 {
    static void main() {
        //1,2,3,4 Meses
        //31,28,31,30 Dias
        int[][] dias = new int [3][3];
        dias[0][0] = 31;
        System.out.println();

        dias[0][0] = 31;
        dias[0][1] = 28;
        dias[0][2] = 31;

        dias[1][0] = 31;
        dias[1][1] = 28;
        dias[1][2] = 31;

        for (int i = 0; i < dias.length; i++) {
            for (int j = 0; j < dias[i].length; j++) {
                System.out.println(dias[i][j]);
            }
        }
        System.out.println("..............");

        for (int[] arrbase: dias) {
            for (int num: arrbase){
                System.out.println(num);
            }
        }
    }
}
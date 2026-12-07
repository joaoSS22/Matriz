public class Matriz {
    public static void main(String[] args) {
        int [][] numeros = new int[2][2];
        numeros = new int[][] {{0 , 1 , 2}, {3 , 4 , 5} , {6 , 7 , 8}};

        for (int i = 0; i < numeros.length; i++){
            for (int j = 0; j < numeros[i].length; j++){
            System.out.print(numeros[i][j]+ " ");
            }
            System.out.println();
        }
    }
}

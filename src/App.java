public class App {

    public static void rotaADerecha(int [] array){
        int numFin = array[9];
        for (int i = array.length-1; i > 0; i--){
            array[i] = array[i-1];
        }
        array[0] = numFin;
    }
    
    public static void pintaTopTabla() {
        System.out.printf("""
                 ___________________________________________________________________________________________
                |           |       |       |       |       |       |       |       |       |       |       |
                |   Índice  |   0   |   1   |   2   |   3   |   4   |   5   |   6   |   7   |   8   |   9   |
                |___________|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|
                |           |       |       |       |       |       |       |       |       |       |       |
                |   Valor   |""");
    }

    public static void pintarBottomTabla() {
        System.out.printf("""

                |___________|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|
                """);
    }

    public static void pintaTablaFUll(int[] array) {
        pintaTopTabla();
        for (int i = 0; i < 10; i++) {
            System.out.printf("""
                    %5s  |""", array[i]);
        }
        pintarBottomTabla();
    }
    public static void main(String[] args) throws Exception {
        int []array;
        array = new int[10];
        for (int i = 0; i < array.length-1; i++){
            array[i] = (int)(Math.random()*101);
        }
        pintaTablaFUll(array);
        System.out.println();
        System.out.println();
        boolean acierta = false;
        int numero = 0;
        while (!acierta){
            numero = Integer.parseInt(System.console().readLine("Introduzca uno de los números del array: "));
            for (int i = 0; i < array.length-1; i++){
                if (array[i] == numero)
                    acierta = true;
            }
            System.out.println((!acierta)?"Ese número no se encuentra en el array":"");
        }
        while (array[0] != numero){
            rotaADerecha(array);
        }
        pintaTablaFUll(array);
    }
}

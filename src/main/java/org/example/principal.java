import java.util.Random;
public class principal {
    public static void main(String[] args) {
        
        Random random = new Random();
        int totalLanzamientos= 100;
        int[] frecuencias= new int [13]; // índices 2-12 se usarán

        //Simular 100 lanzamientos de 2 dados
        for(int i =0; i< totalLanzamientos; i++){
            int dado1 = random.nextInt(6) + 1; // 1 a 6
            int dado2 = random.nextInt(6) + 1; // 1 + 6
            int suma = dado1 + dado2;
            frecuencias[suma]++;
        }
        // Calculo la suma mas frecuente
        int sumamasfrecuente = 2;
        for (int i = 3; i <= 12; i++){
            if (frecuencias[i] > frecuencias[sumamasfrecuente]){
                sumamasfrecuente =i;
            }
        }
        // Muestro el resultado en formato de tabla
        System.out.println("Resultados del simulador de dados (100 lanzamientos)");
        System.out.println("----------------------------------------------------");
        System.out.printf("%-10s %-15s %-10s%n", "Suma", "Frecuencia", "Porcentaje");
        System.out.println("----------------------------------------------------");

        for (int i = 2; i <= 12; i++) {
            double porcentaje = (frecuencias[i] / (double) totalLanzamientos) * 100;
            System.out.printf("%-10d %-15d %-9.2f%%%n", i, frecuencias[i], porcentaje);
        }

        System.out.println("----------------------------------------------------");
        System.out.println("La suma más frecuente fue: " + sumamasfrecuente + " (con " + frecuencias[sumamasfrecuente] + " apariciones)");
    }

}
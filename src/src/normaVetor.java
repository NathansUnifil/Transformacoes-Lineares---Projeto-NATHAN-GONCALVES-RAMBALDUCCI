public class normaVetor {
    public static double L2(double[] vetor) { // Calcula a norma da raiz da soma de quadrados de um vetor
        double resultado = 0.0;
        for (double x : vetor) { // Percorre cada elemento do vetor e soma com resultado
            resultado += x * x; // Soma de cada componente
        }
        return Math.sqrt(resultado); // A norma é a raiz quadrada da soma dos quadrados
    }

    void main() {
        double[] vetor = {2.0, 80.0};
        double norma = L2(vetor); // Calcula a norma L2 do vetor
        System.out.println(norma+ " "); // Exibe o resultado
        
    }
}

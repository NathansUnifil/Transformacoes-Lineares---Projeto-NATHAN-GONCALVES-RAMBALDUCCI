public class igual {

    // Retorna true se os dois ints tiverem o mesmo tamanho e os mesmos valores.
    public static boolean iguais(int[] x, int[] z) {
        if (x == z) return true; // Se ambas as referências apontam para o mesmo objeto, são iguais
        if (x == null || z == null) return false; // Se pelo menos um é null, então não podem ser iguais.
        if (x.length != z.length) return false; // Se os tamanhos são diferentes, os arrays não são iguais

        for (int i = 0; i < x.length; i++) { // Compara elemento por elemento
            if (x[i] != z[i]) {
                return false; // Se encontrar uma diferença, já pode retornar false
            }
        }
        return true; // Se passou por todos o laços sem encontrar diferenças, são iguais
    }

    void main() {
        int[] vetor1 = {1, 2, 3, 4, 5};
        int[] vetor2 = {1, 2, 3, 4, 5};
        int[] vetor3 = {1, 2, 3, 4, 6};
        int[] vetor4 = {1, 2, 3};

        // Testando cada vetor
        System.out.println("vetor1 e vetor2: " + iguais(vetor1, vetor2));
        System.out.println("vetor1 e vetor3: " + iguais(vetor2, vetor3));
        System.out.println("vetor1 e vetor4: " + iguais(vetor3, vetor4));
        System.out.println("vetor1 e nulo: " + iguais(vetor4, null));
        System.out.println("null e nulo: " + iguais(null, null));
    }
}

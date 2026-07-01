static void multiEscalar(int[][] esca, int x) { // metodo principal da

    // numero de linhas em uma matriz
    int linha = esca.length;

    // numero de colunas em uma matriz
    int coluna = esca[0].length;

    // Multiplição. Cada elemento da matriz é multiplicado pelo variavel vetor nesta "for" loop.
    for (int i = 0; i < linha; i++)
        for (int j = 0; j < coluna; j++)
            esca[i][j] *= x;
}

void main() {

    // Matriz exemplo para multiplicação
    int[][] matriz = {{6, 20, 40}, {9, 8, -2}, {2, 1, -90}};

    int x = 5; //Variavel para multiplicar

    multiEscalar(matriz, x);
    for (int[] linha : matriz) {
        for (int resultado : linha) //imprimos o resultado de cada elemento da matriz individualmete
            IO.print(resultado + " ");
        IO.println();
    }
}

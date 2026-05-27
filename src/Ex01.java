public class Ex01 {

    void main(){

        int[] numeros = {1, 2, 7, 9, 4, 6};
        int menor = 1, maior = 0;

        for (int i = 0; i < numeros.length; i++){

            if (menor > numeros[i]){
                menor = numeros[i];
            }
            if (maior < numeros[i]){
                maior = numeros[i];
            }
        }
        IO.println("Menor número: " + menor);
        IO.println("Maior número: " + maior);
    }
}
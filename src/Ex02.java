import java.util.Arrays;

public class Ex02 {

    void main(){

    int[] numeros = {1, 2, 7, 9, 4, 6};

        Arrays.sort(numeros);

        for (int i = 5; i >= 0; i--)

            if (numeros[i]%2 == 0){

                IO.println("Números pares: " + numeros[i]);

            }
    }
}
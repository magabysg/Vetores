public class caderno {

    void main(){

        int[] impares = {3, 6, 9, 10};

        for (int i = 0; i < impares.length; i++){

            if (impares[i]%2 == 1){
                IO.println("Números impares: " + impares[i]);

            }
        }
    }
}
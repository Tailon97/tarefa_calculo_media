public class media {

    public static void main(String[] args) {;
        Soma();
    }
    public static void Soma(){
        System.out.println(">> Notas Bimestrais <<");
        int nota1 = 10;
        System.out.println("Primeiro Bismetre " + nota1);
        int nota2 = 7;
        System.out.println("Segundo Bimestre " + nota2);
        int nota3 = 5;
        System.out.println("Terceiro Bimestre " + nota3);
        int nota4 = 9;
        System.out.println("Quarto Bimestre " + nota4);
        int mediaFinal = (nota1+nota2+nota3+nota4)/4;
        System.out.println("Sua media Final foi " + mediaFinal);

        if(mediaFinal >= 5){
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }

}

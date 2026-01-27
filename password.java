import java.util.Scanner;

public class password{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        boolean bandera = false;
        String user = "Carolina";
        String password = "123";

        System.out.println("Tu usuario es: ");
        user = sc.nextLine();
        System.out.println("Tu contraseña es: ");
        password = sc.nextLine();




       if(user.equals("Carolina") && password.equals("123")){
        bandera = true;
       }

       if (bandera == true){
         System.out.println("Bienvenido ");
       }else{
         System.out.println("Usuario y contraseña incorrectos ");
       }

    

    }
}
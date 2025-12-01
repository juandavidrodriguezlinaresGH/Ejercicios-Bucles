
package ejerciciosbucles;

import java.util.Scanner;

/**
 *
 * @author JOHANNA
 */
public class Ejerciciosbucles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CuentaRegresiva();
        
        
    }
    
    
    static void LimiteTeclado(){
    Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese un limite para ver numeros");
        int limite;
        int contador=0;
        limite=teclado.nextInt();
        
        while(limite>contador){
            System.out.println("Numero : " + (contador+1));
            contador++;
        
        }
        /*
        Establece un limite. si el limite es mayor al(contador) 
        se ejecuta la sentencia hasta el limite pruesto ya que se estan comparando.
        
        */
        
    }
    
    
   static void NumerosHasta35(){
        
       for(int i=0;i<35;i++){
            System.out.println("Numero:" + (i+1) );
         
        }
       /*
       se pone un bucle for con i inicializado en 0 se estableze el limite en menos de 35. recorre
       hasta 35 y para imprimirlo se agrega uno para que empieze en 1
       */
   }
   
   
   
   static void Numeros200(){
   for(int i =200;i<=250;i++){
       int incremento=i++;
       System.out.println("Numero: " + (incremento));
       /*
       se pone un bucle for con i inicializado en 200 se estableze el limite en igual 250. recorre
       hasta igual a 250, se genera otro incremento para que se cuente de dos en dos hasta el limite
       */
   }
       
   }
   static void CuentaRegresiva(){
       int contador=10;
       while(contador>0){
            System.out.println("Numero : " + (contador));
            contador--;
   /*
     se establace el contador en 10 para que se el limite y si este es mayor a 0 se va decrementando.
            por lo cual se imprime desde 10 hasta 1.
            */
   }
       System.out.println("*****FELIZ ANO*******");
   
   }
   
   static void PalabrasSalir(){
       System.out.println("INGRESE UN PALABRA HASTA QUE DESEE SALIR");
        Scanner teclado = new Scanner(System.in);
        String Palabra=teclado.nextLine();
        boolean bandera=true;  
        
        
        while(!Palabra.equalsIgnoreCase("salir") && bandera==true){
            
           System.out.println("su palabra es" + "\t"+Palabra);
            if(Palabra.equalsIgnoreCase("Salir")){
            bandera=false;
            
            }else{
         
         System.out.println("Ingrese otra palabra");
         Palabra=teclado.nextLine();
     
         
            }
        
        
        }
   /*
        
     
        

   }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication6;

    import java.util.HashMap;

public class JavaApplication6 {

    public static void main(String[] args) {   
      
        HashMap<String, Object> informacionPersonal = new HashMap<>();
       
        informacionPersonal.put("nombre", "Juan");     
        informacionPersonal.put("edad", 25);      
        informacionPersonal.put("ciudad", "Quito");
        informacionPersonal.put("ciudad", "Guayaquil");      
        informacionPersonal.put("profesion", "Ingeniero");   
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0999999999");
        }
       
        informacionPersonal.remove("edad");

        System.out.println("Contenido final del HashMap:");
        System.out.println(informacionPersonal);
    }
}
    
    


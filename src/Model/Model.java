
package Model;

public class Model {
    
    
    public boolean validarNombre(String nombre){
        if(nombre.length() <= 20 && nombre != null){
            return true;
        }
        
        return false;
    }
    
    public boolean validarApellido(String apellido){

        return apellido != null && apellido.matches("[a-zA-ZÁÉÍÓÚáéíóúÑñ]{1,20}");
    }
    
    public boolean validarDni(String dni){
        
        if(!dni.matches("\\d{8}")){
            return false;
        }

        int numeroDni = Integer.parseInt(dni);

        return numeroDni >= 10000000 && numeroDni <= 60000000;
    }
    
    public boolean validarPasaporte(String pasaporte){

        if(!pasaporte.matches("[A-Z]\\d{8}")){
            return false;
        }
        
        int numeroPasaporte = Integer.parseInt(pasaporte.substring(1));
        
        return numeroPasaporte >= 10000000 && numeroPasaporte <= 60000000;
    }
    
    public boolean validarTelefono(String telefono){
        
        
        if(!telefono.matches("\\d{7}")){
            
            return false;
            
        }
        
        return true;
    }
    
    public boolean validarCodigoPostal(String codigoPostal){
        
        if(!codigoPostal.matches("\\d{4}")){
            return false;
        }
        
        return true;
    }
    
    public boolean validarDomicilio(String domicilio){
        
        return domicilio != null && domicilio.length() <= 50 && !domicilio.trim().isEmpty();
    }
    
}    

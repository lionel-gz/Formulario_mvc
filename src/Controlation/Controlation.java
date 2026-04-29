
package Controlation;

import Ife.Ver;
import Model.Model;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.MatteBorder;

public class Controlation  implements ActionListener{
    
    public Ver ver;
    public Model model;

    public Controlation(Ver ver,Model model) {
        
        this.ver = ver;
        this.model = model;
        
        this.ver.setVisible(true);
        this.ver.setTitle("FORMULARIO");
        
        this.ver.setLocationRelativeTo(null);
        
        this.ver.titulo.setEditable(false);
        this.ver.nombre.setEditable(false);
        this.ver.apellido.setEditable(false);
        this.ver.dni.setEditable(false);
        this.ver.pasaporte.setEditable(false);
        this.ver.telefono.setEditable(false);
        this.ver.codigo_postal.setEditable(false);
        this.ver.domicilio.setEditable(false);
        
        this.ver.nombre.setBorder(null);
        this.ver.apellido.setBorder(null);
        this.ver.dni.setBorder(null);
        this.ver.pasaporte.setBorder(null);
        this.ver.telefono.setBorder(null);
        this.ver.codigo_postal.setBorder(null);
        this.ver.domicilio.setBorder(null);
        
        this.ver.broki.setEditable(false);
        
        this.ver.campo_nombre.setBorder(null);
        this.ver.campo_apellido.setBorder(null);
        this.ver.campo_dni.setBorder(null);
        this.ver.campo_pasaporte.setBorder(null);
        this.ver.campo_telefono.setBorder(null);
        this.ver.campo_codigo_postal.setBorder(null);
        this.ver.campo_domicilio.setBorder(null);
        this.ver.broki.setBorder(null);
        
        this.ver.boton_limpiar.addActionListener(this);
        this.ver.boton_cerrar.addActionListener(this);
        this.ver.boton_validar.addActionListener(this);
        
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == this.ver.boton_limpiar){
            limpiarFormulario();
        }

        if (e.getSource() == this.ver.boton_cerrar) {
            System.out.println("Que tenga buen dia :v");
            System.exit(0);
        }

        if (e.getSource() == this.ver.boton_validar) {
            validar();
        }
    }

    public void limpiarFormulario() {

        this.ver.campo_nombre.setText("");
        this.ver.campo_apellido.setText("");
        this.ver.campo_dni.setText("");
        this.ver.campo_pasaporte.setText("");
        this.ver.campo_telefono.setText("");
        this.ver.campo_codigo_postal.setText("");
        this.ver.campo_domicilio.setText("");

    }

    public void validar() {

        boolean validacionTotal = true;

        validacionTotal = validacionTotal && model.validarNombre(ver.campo_nombre.getText());
        validacionTotal = validacionTotal && model.validarApellido(ver.campo_apellido.getText());
        validacionTotal = validacionTotal && model.validarTelefono(ver.campo_telefono.getText());
        validacionTotal = validacionTotal && model.validarCodigoPostal(ver.campo_codigo_postal.getText());
        validacionTotal = validacionTotal && model.validarDomicilio(ver.campo_domicilio.getText());

        validacionTotal = validacionTotal && validarDocumento();

        if (!model.validarNombre(ver.campo_nombre.getText())) {
            JOptionPane.showMessageDialog(null, "Nombre inválido");
            ver.campo_nombre.requestFocus();
            return;
        }

        if (!model.validarApellido(ver.campo_apellido.getText())) {
            JOptionPane.showMessageDialog(null, "Apellido inválido");
            ver.campo_apellido.requestFocus();
            return;
        }

        if (!validarDocumento()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un DNI o un Pasaporte válido");
            ver.campo_dni.requestFocus();
            return;
        }

        if (!model.validarTelefono(ver.campo_telefono.getText())) {
            JOptionPane.showMessageDialog(null, "Teléfono inválido");
            ver.campo_telefono.requestFocus();
            return;
        }

        if (!model.validarCodigoPostal(ver.campo_codigo_postal.getText())) {
            JOptionPane.showMessageDialog(null, "Código Postal inválido");
            ver.campo_codigo_postal.requestFocus();
            return;
        }

        if (!model.validarDomicilio(ver.campo_domicilio.getText())) {
            JOptionPane.showMessageDialog(null, "Domicilio inválido");
            ver.campo_domicilio.requestFocus();
            return;
        }

        JOptionPane.showMessageDialog(null, "Formulario validado correctamente");

    }
    
        public boolean validarDocumento(){

        String dni = ver.campo_dni.getText();
        String pasaporte = ver.campo_pasaporte.getText();

        boolean dniVacio = dni.isEmpty();
        boolean pasaporteVacio = pasaporte.isEmpty();

        if(dniVacio && pasaporteVacio){
            
            return false;
        }

        if(!dniVacio && !pasaporteVacio){
            return false;
        }

        if(!dniVacio){
            
            return model.validarDni(dni);
        }

        return model.validarPasaporte(pasaporte);
        
    }
}

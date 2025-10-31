package RegistrarDatos;

import Persona.Cliente;
import Persona.Empleado;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class RegistrarDatosTxt implements RegistroDatos {

    public static final String Cliente_File = "Cliente.txt";
    public static final String Empleado_File = "Empleado.txt";

    @Override
    public void guardarCliente(Cliente cliente) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Cliente_File,true))){
            StringBuilder Clientetxt = new StringBuilder();
            Clientetxt.append(cliente.mostrarInfoGuardada());
            bw.newLine();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void guardaeEmpleado(Empleado empleado) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Empleado_File,true))){
            StringBuilder Empleadotxt = new StringBuilder();
            Empleadotxt.append(empleado.mostrarInfoGuardada());
            bw.newLine();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}

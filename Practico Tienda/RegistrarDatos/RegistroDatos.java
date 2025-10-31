package RegistrarDatos;

import Persona.Cliente;
import Persona.Empleado;

public interface RegistroDatos {
    void guardarCliente(Cliente cliente);
    void guardaeEmpleado(Empleado empleado);
    // guardar producto, venta,   pedir listas
}

package com.ieschabas.Empresa;

public class Gerente extends Empleado {

    public void verificarAccesosGerente() {
        System.out.println("Accesos desde Gerente (misma clase y mismo paquete + herencia)");

        System.out.println("Salario (default): " + salario);
        System.out.println("Departamento (protected): " + departamento);
        System.out.println("Empresa (public): " + empresa);

        mostrarBasico();
        mostrarDepartamento();
        mostrarDatos();
    }
}

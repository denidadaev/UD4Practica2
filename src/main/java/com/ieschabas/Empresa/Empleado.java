package com.ieschabas.Empresa;

public class Empleado {

    private String nombre = "Deni Dadaev";
    double salario = 35000.0;
    protected String departamento = "Ventas";
    public String empresa = "MiEmpresa S.A.";

    private void registrar() {
        System.out.println("Registrando empleado");
    }

    void mostrarBasico() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
    }

    protected void mostrarDepartamento() {
        System.out.println("Departamento: " + departamento);
    }

    public void mostrarDatos() {
        System.out.println("<<<<<<<<<<<< Mostrando todos los datos desde mostrarDatos() >>>>>>>>>");
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
        System.out.println("Departamento: " + departamento);
        System.out.println("Empresa: " + empresa);

        registrar();
        mostrarBasico();
        mostrarDepartamento();
        System.out.println(" ");
    }
}
package com.ieschabas.Pruebas;

import com.ieschabas.Empresa.Empleado;
import com.ieschabas.Empresa.Gerente;

public class TestAcceso {

    public static void main(String[] args) {

        System.out.println("<<<<< Crear objeto de empleado >>>>>>>");
        Empleado emp = new Empleado();
        System.out.println("Empresa (public): " + emp.empresa);
        emp.mostrarDatos();

        System.out.println("<<<<<< Crear objeto de gerente>>>>>>>>>");
        Gerente ger = new Gerente();
        System.out.println("Empresa desde Gerente: " + ger.empresa);

        ger.mostrarDatos();

        System.out.println("Llamada al método propio de Gerente");
        ger.verificarAccesosGerente();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package guanarent;

/**
 *
 * @author User
 */
import guanarent.modelo.Propietario;
import guanarent.modelo.Inquilino;
import java.time.LocalDate;
import guanarent.modelo.Vivienda;
import guanarent.modelo.Alquileres;
import guanarent.modelo.Mensualidades;
import guanarent.modelo.GestorPropietarios;
import guanarent.modelo.GestorInquilinos;
import guanarent.modelo.GestorVivienda;
import guanarent.modelo.GestorAlquileres;
import guanarent.modelo.GestorMensualidades;
import guanarent.modelo.GestorGanancias;

public class GuanaRent {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Propietario p1 = new Propietario("101110111", "Juan Perez", "Masculino", 
                                          "Liberia, Guanacaste", "8888-8888", "juan@correo.com");
        
        System.out.println(p1.toString());
        System.out.println("Cédula: " + p1.getCedPropiet());
        System.out.println("Nombre: " + p1.getNomPropiet());
        
                Inquilino i1 = new Inquilino("205230445", "Maria Rojas", "Femenino", 
                                      LocalDate.of(1995, 6, 20), "Nicoya, Guanacaste", 
                                      "8777-7777", "maria@correo.com", "Docente");
        
        System.out.println(i1.toString());
        System.out.println("Nombre inquilino: " + i1.getNomInqui());
        System.out.println("Fecha nacimiento: " + i1.getFechNac());
        
                Vivienda v1 = new Vivienda("V001", "Casa en Liberia", "Barrio San Roque, Liberia", 
                                    120.5, 300.0, "Block", true, 3, 2, "Pavimentada", 
                                    350000, 175000, p1, "Disponible");
        
        System.out.println(v1.toString());
        System.out.println("Dueño de la vivienda: " + v1.getPropietario().getNomPropiet());
        
                Alquileres a1 = new Alquileres(1, LocalDate.of(2026, 8, 1), 12, 2, 1, 
                                        175000, 350000, 5.0, 
                                        i1.getCedInqui(), v1.getIdVivienda(), "Vigente");
        
        System.out.println(a1.toString());
        System.out.println("Cédula inquilino del alquiler: " + a1.getCedInquilino());
        System.out.println("Vivienda alquilada: " + a1.getIdVivienda());
        
                Mensualidades m1 = new Mensualidades(1, a1.getNumAlquiler(), LocalDate.now(), 
                                              i1.getNomInqui(), 8, 2026, 
                                              10.0, 315000, "Pendiente");
        
        System.out.println(m1.toString());
       
                System.out.println("\n--- PRUEBA GESTOR PROPIETARIOS ---");
        GestorPropietarios gestorProp = new GestorPropietarios();

        // Insertar
        boolean r1 = gestorProp.insertar(p1);
        System.out.println("Insertar p1 (nuevo): " + r1);

        boolean r2 = gestorProp.insertar(p1);
        System.out.println("Insertar p1 otra vez (duplicado): " + r2);

        // Mostrar todos
        System.out.println("Lista de propietarios: " + gestorProp.mostrarTodos());

        // Modificar
        boolean r3 = gestorProp.modificar("101110111", "Juan Perez Mora", "Masculino", 
                                           "Liberia Centro", "8888-9999", "juanperez@correo.com");
        System.out.println("Modificar cédula existente: " + r3);
        System.out.println("Propietario modificado: " + gestorProp.buscarPorCedula("101110111"));

        // Eliminar
        boolean r4 = gestorProp.eliminar("999999999");
        System.out.println("Eliminar cédula inexistente: " + r4);

        boolean r5 = gestorProp.eliminar("101110111");
        System.out.println("Eliminar cédula existente: " + r5);
        System.out.println("Lista después de eliminar: " + gestorProp.mostrarTodos());
        
        System.out.println("\n--- PRUEBA GESTOR ALQUILERES ---");
        
        GestorInquilinos gestorInq = new GestorInquilinos();
        gestorInq.insertar(i1);

        GestorVivienda gestorViv = new GestorVivienda();
        gestorViv.insertar(v1);

        GestorAlquileres gestorAlq = new GestorAlquileres();

        // Caso válido
        String res1 = gestorAlq.insertar(a1, gestorInq, gestorViv);
        System.out.println("Insertar alquiler válido: " + res1);

        // Caso con cédula de inquilino que NO existe
        Alquileres aInvalido = new Alquileres(2, LocalDate.now(), 12, 1, 0, 
                                               100000, 200000, 5.0, 
                                               "999999999", v1.getIdVivienda(), "Vigente");
        String res2 = gestorAlq.insertar(aInvalido, gestorInq, gestorViv);
        System.out.println("Insertar con cédula inexistente: " + res2);

        // Caso con id de vivienda que NO existe
        Alquileres aInvalido2 = new Alquileres(3, LocalDate.now(), 12, 1, 0, 
                                                100000, 200000, 5.0, 
                                                i1.getCedInqui(), "V999", "Vigente");
        String res3 = gestorAlq.insertar(aInvalido2, gestorInq, gestorViv);
        System.out.println("Insertar con vivienda inexistente: " + res3);

        // Siguiente número de consecutivo
        System.out.println("Siguiente número de alquiler: " + gestorAlq.generarSiguienteNumero());
        
        System.out.println("\n--- PRUEBA GESTOR MENSUALIDADES ---");
        
        GestorMensualidades gestorMens = new GestorMensualidades();

        // Generar mensualidades para agosto 2026 (temporada baja, 10% descuento)
        String resMens1 = gestorMens.generarMensualidades(8, 2026, gestorAlq, gestorInq);
        System.out.println("Generar mensualidades agosto 2026: " + resMens1);
        System.out.println("Lista de mensualidades: " + gestorMens.mostrarTodos());

        // Intentar generar de nuevo para el mismo mes/año (no debería duplicar)
        String resMens2 = gestorMens.generarMensualidades(8, 2026, gestorAlq, gestorInq);
        System.out.println("Generar otra vez agosto 2026: " + resMens2);

        // Generar para un mes de temporada alta (diciembre 2026, 0% descuento)
        String resMens3 = gestorMens.generarMensualidades(12, 2026, gestorAlq, gestorInq);
        System.out.println("Generar mensualidades diciembre 2026: " + resMens3);
        System.out.println("Total mensualidades en lista: " + gestorMens.mostrarTodos().size());

        // Intentar generar para una fecha pasada
        String resMens4 = gestorMens.generarMensualidades(1, 2020, gestorAlq, gestorInq);
        System.out.println("Generar para fecha pasada (2020): " + resMens4);
        
        System.out.println("\n--- PRUEBA MODIFICAR ESTADO ALQUILER ---");
        boolean resEstado1 = gestorAlq.modificarEstado(1, "Vencido");
        System.out.println("Modificar estado alquiler 1 (existe): " + resEstado1);
        System.out.println("Alquiler 1 ahora: " + gestorAlq.buscarPorNumero(1));

        boolean resEstado2 = gestorAlq.modificarEstado(99, "Cancelado");
        System.out.println("Modificar estado alquiler 99 (no existe): " + resEstado2);
        
                System.out.println("\n--- PRUEBA GESTOR GANANCIAS ---");
        
        GestorGanancias gestorGan = new GestorGanancias();

        double gananciaAgosto = gestorGan.calcularGananciaMensual(8, 2026, gestorAlq, gestorMens);
        System.out.println("Ganancia agosto 2026: " + gananciaAgosto);

        double gananciaDiciembre = gestorGan.calcularGananciaMensual(12, 2026, gestorAlq, gestorMens);
        System.out.println("Ganancia diciembre 2026: " + gananciaDiciembre);

        double gananciaAnual = gestorGan.calcularGananciaAnual(2026, gestorAlq, gestorMens);
        System.out.println("Ganancia total año 2026: " + gananciaAnual);
    }
}

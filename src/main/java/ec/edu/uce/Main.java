package ec.edu.uce;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.DepartamentoService;
import ec.edu.uce.application.service.HorarioService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.ProyectoService;
import ec.edu.uce.domain.model.Departamento;
import ec.edu.uce.domain.model.Horario;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.model.Proyecto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
        @Inject
        private ProfesorService profesorService;

        @Inject
        private ProyectoService proyectoService;
        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion a la base de datos POSTGRES!");/* 
            LocalDateTime timeInicio = LocalDateTime.of(2026, 11, 12, 7, 01, 56);
            LocalDateTime timeFin = LocalDateTime.of(2026, 11, 12, 14, 12, 12);
            Horario horario = new Horario("Lunes", timeInicio, timeFin);
            Horario horario1 = new Horario("Lunes", LocalDateTime.now(), timeFin);
            Profesor profesor = new Profesor("Camila", "Dalas",
                    "Quimica",
                    "0945324685",
                    "G",
                    "1712345378");

            Profesor profesor1 = new Profesor("Andy", "Suquilandi",
                    "Quimica",
                    "0945326185",
                    "M",
                    "1717345128");

            List<Profesor> profesores = new ArrayList<>();
            profesores.add(profesor1);
            profesores.add(profesor);
            Departamento departamento = new Departamento();

            System.out.println("Guardadando datos");
            profesorService.guardarRe(profesor, horario);
            profesorService.guardarRe(profesor1, horario1);
            departamento.setNombre("Departamento de Quimica");
            departamentoService.insertar(departamento, profesores);

            Proyecto proyecto1 = new Proyecto("Inteligencia Artificial",timeInicio ,timeFin);

            Proyecto proyecto2 = new Proyecto("Robótica",timeInicio ,timeFin);

            List<Proyecto> proyectos = new ArrayList<>();

            proyectos.add(proyecto1);
            proyectos.add(proyecto2);
            


            profesorService.guardarPro(profesor,proyectos);*/

            System.out.println("Profesor y lista de proyectos");
            Profesor profesor = profesorService.seleccionarPorId(1);
            System.out.println(profesor.toString());

            List<Proyecto> proyectos = profesor.getProyectos();
            for (Object elem1 : proyectos) {
                System.out.println(elem1.toString());
            }
            
            System.out.println("Proyecot y lista de profesor");
            Proyecto proyecto =proyectoService.encontrarId(1);
            System.out.println(proyecto.toString());

            List<Profesor> profesores = proyecto.getProfesores();
            for (Object elem : profesores) {
                System.out.println(elem.toString());
            }
            return 0;
        }

    }
}

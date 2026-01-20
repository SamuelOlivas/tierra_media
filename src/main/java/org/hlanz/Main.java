package org.hlanz;

import org.hlanz.dao.PersonajeDAO;
import org.hlanz.dao.RazaDAO;
import org.hlanz.model.Personaje;
import org.hlanz.model.Raza;
import org.hlanz.util.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Inicializar DAOs
        RazaDAO razaDAO = new RazaDAO();
        PersonajeDAO personajeDAO = new PersonajeDAO();

        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTIÓN DE LA TIERRA MEDIA                ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");

        // 1. INSERCIÓN DE RAZAS (mínimo 4)
        System.out.println("1. INSERTANDO RAZAS");

        Raza hobbit = new Raza();
        hobbit.setNombre("Hobbit");
        hobbit.setHabilidadEspecial("Sigilo y resistencia");
        hobbit.setReinoOrigen("La Comarca");
        hobbit.setEsperanzaVida(100);
        razaDAO.guardar(hobbit);

        Raza elfo = new Raza();
        elfo.setNombre("Elfo");
        elfo.setHabilidadEspecial("Inmortalidad y visión aguda");
        elfo.setReinoOrigen("Rivendel");
        elfo.setEsperanzaVida(999999);
        razaDAO.guardar(elfo);

        Raza humano = new Raza();
        humano.setNombre("Humano");
        humano.setHabilidadEspecial("Adaptabilidad y coraje");
        humano.setReinoOrigen("Gondor");
        humano.setEsperanzaVida(80);
        razaDAO.guardar(humano);

        Raza enano = new Raza();
        enano.setNombre("Enano");
        enano.setHabilidadEspecial("Fuerza y artesanía");
        enano.setReinoOrigen("Erebor");
        enano.setEsperanzaVida(250);
        razaDAO.guardar(enano);

        System.out.println("✓ 4 razas insertadas correctamente\n");

        // 2. INSERCIÓN DE PERSONAJES (mínimo 8, al menos 2 por raza)
        System.out.println("2. INSERTANDO PERSONAJES");

        // Hobbits (2)
        Personaje frodo = new Personaje();
        frodo.setNombre("Frodo Bolsón");
        frodo.setEdad(50);
        frodo.setArmaPrincipal("Dardo");
        frodo.setNivelPoder(45.0);
        frodo.setFechaAparicion(LocalDate.of(2968, 9, 22));
        frodo.setRaza(hobbit);
        personajeDAO.guardar(frodo);

        Personaje sam = new Personaje();
        sam.setNombre("Sam Gamyi");
        sam.setEdad(38);
        sam.setArmaPrincipal("Sartén");
        sam.setNivelPoder(40.0);
        sam.setFechaAparicion(LocalDate.of(2980, 4, 6));
        sam.setRaza(hobbit);
        personajeDAO.guardar(sam);

        // Elfos (2)
        Personaje legolas = new Personaje();
        legolas.setNombre("Legolas");
        legolas.setEdad(2931);
        legolas.setArmaPrincipal("Arco élfico");
        legolas.setNivelPoder(80.0);
        legolas.setFechaAparicion(LocalDate.of(87, 1, 1));
        legolas.setRaza(elfo);
        personajeDAO.guardar(legolas);

        Personaje galadriel = new Personaje();
        galadriel.setNombre("Galadriel");
        galadriel.setEdad(7000);
        galadriel.setArmaPrincipal("Nenya");
        galadriel.setNivelPoder(95.0);
        galadriel.setFechaAparicion(LocalDate.of(1, 1, 1));
        galadriel.setRaza(elfo);
        personajeDAO.guardar(galadriel);

        // Humanos (2)
        Personaje aragorn = new Personaje();
        aragorn.setNombre("Aragorn");
        aragorn.setEdad(87);
        aragorn.setArmaPrincipal("Andúril");
        aragorn.setNivelPoder(85.0);
        aragorn.setFechaAparicion(LocalDate.of(2931, 3, 1));
        aragorn.setRaza(humano);
        personajeDAO.guardar(aragorn);

        Personaje boromir = new Personaje();
        boromir.setNombre("Boromir");
        boromir.setEdad(41);
        boromir.setArmaPrincipal("Espada");
        boromir.setNivelPoder(70.0);
        boromir.setFechaAparicion(LocalDate.of(2978, 1, 1));
        boromir.setRaza(humano);
        personajeDAO.guardar(boromir);

        // Enanos (2)
        Personaje gimli = new Personaje();
        gimli.setNombre("Gimli");
        gimli.setEdad(139);
        gimli.setArmaPrincipal("Hacha de batalla");
        gimli.setNivelPoder(75.0);
        gimli.setFechaAparicion(LocalDate.of(2879, 1, 1));
        gimli.setRaza(enano);
        personajeDAO.guardar(gimli);

        Personaje thorin = new Personaje();
        thorin.setNombre("Thorin Escudo de Roble");
        thorin.setEdad(195);
        thorin.setArmaPrincipal("Orcrist");
        thorin.setNivelPoder(78.0);
        thorin.setFechaAparicion(LocalDate.of(2746, 1, 1));
        thorin.setRaza(enano);
        personajeDAO.guardar(thorin);

        System.out.println("✓ 8 personajes insertados correctamente\n");

        // 3. CONSULTA DE TODOS LOS PERSONAJES
        System.out.println("3. CONSULTA DE TODOS LOS PERSONAJES");

        List<Personaje> todosPersonajes = personajeDAO.obtenerTodos();
        System.out.println("Total de personajes: " + todosPersonajes.size());
        for (Personaje p : todosPersonajes) {
            System.out.println("  - " + p.getNombre() + " (Raza: " + p.getRaza().getNombre() +
                    ", Poder: " + p.getNivelPoder() + ")");
        }
        System.out.println();

        // 4. BÚSQUEDA DE PERSONAJES POR RAZA
        System.out.println("4. BÚSQUEDA DE PERSONAJES POR RAZA (Elfos)");

        List<Personaje> elfos = personajeDAO.buscarPorRaza(elfo.getId());
        System.out.println("Personajes de raza Elfo:");
        for (Personaje p : elfos) {
            System.out.println("  - " + p.getNombre() + " (Edad: " + p.getEdad() + " años)");
        }
        System.out.println();

        // 5. BÚSQUEDA POR RANGO DE NIVEL DE PODER
        System.out.println("5. BÚSQUEDA POR RANGO DE NIVEL DE PODER (70-90)");

        List<Personaje> poderosos = personajeDAO.buscarPorRangoNivelPoder(70.0, 90.0);
        System.out.println("Personajes con nivel de poder entre 70 y 90:");
        for (Personaje p : poderosos) {
            System.out.println("  - " + p.getNombre() + " (Poder: " + p.getNivelPoder() + ")");
        }
        System.out.println();

        // 6. ACTUALIZACIÓN DEL NIVEL DE PODER DE UN PERSONAJE
        System.out.println("6. ACTUALIZACIÓN DEL NIVEL DE PODER");

        System.out.println("Nivel de poder de Frodo antes: " + frodo.getNivelPoder());
        frodo.setNivelPoder(55.0);
        personajeDAO.actualizar(frodo);

        // Verificar actualización
        Personaje frodoActualizado = personajeDAO.obtenerPorId(frodo.getId());
        System.out.println("Nivel de poder de Frodo después: " + frodoActualizado.getNivelPoder());
        System.out.println();

        // 7. ELIMINACIÓN DE UN PERSONAJE
        System.out.println("7. ELIMINACIÓN DE UN PERSONAJE");

        System.out.println("Eliminando a Boromir...");
        personajeDAO.eliminar(boromir.getId());

        // Verificar eliminación
        Personaje boromirEliminado = personajeDAO.obtenerPorId(boromir.getId());
        System.out.println("¿Boromir existe?: " + (boromirEliminado != null ? "Sí" : "No"));
        System.out.println();

        // 8. LISTADO DE PERSONAJES DE UNA RAZA ESPECÍFICA
        System.out.println("8. LISTADO DE PERSONAJES DE RAZA HOBBIT");

        Raza hobbitConPersonajes = razaDAO.obtenerConPersonajes(hobbit.getId());
        System.out.println("Raza: " + hobbitConPersonajes.getNombre());
        System.out.println("Habilidad especial: " + hobbitConPersonajes.getHabilidadEspecial());
        System.out.println("Personajes:");
        for (Personaje p : personajeDAO.buscarPorRaza(hobbit.getId())) {
            System.out.println("  - " + p.getNombre());
        }
        System.out.println();

        // 9. MOSTRAR LOS 5 PERSONAJES MÁS PODEROSOS
        System.out.println("9. TOP 5 PERSONAJES MÁS PODEROSOS");

        List<Personaje> top5 = personajeDAO.obtenerMasPoderosos(5);
        int posicion = 1;
        for (Personaje p : top5) {
            System.out.println("  " + posicion + ". " + p.getNombre() +
                    " - Poder: " + p.getNivelPoder() + " - Raza: " + p.getRaza().getNombre());
            posicion++;
        }
        System.out.println();

        // 10. CONSULTAS ADICIONALES
        System.out.println("10. CONSULTAS ADICIONALES");

        // Búsqueda por arma
        System.out.println("\n→ Personajes que usan 'Dardo':");
        List<Personaje> usanDardo = personajeDAO.buscarPorArma("Dardo");
        for (Personaje p : usanDardo) {
            System.out.println("  - " + p.getNombre());
        }

        // Búsqueda de razas por reino
        System.out.println("\n→ Razas originarias de 'Erebor':");
        List<Raza> razasErebor = razaDAO.buscarPorReino("Erebor");
        for (Raza r : razasErebor) {
            System.out.println("  - " + r.getNombre() + " (Esperanza de vida: " + r.getEsperanzaVida() + " años)");
        }

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("          FIN DE LA DEMOSTRACIÓN");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Cerrar SessionFactory
        HibernateUtil.shutdown();
    }
}

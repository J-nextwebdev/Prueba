package model;

import service.IDAO;
import service.ImpliDao;

import java.util.HashSet;
import java.util.Set;

public class Main {


    private static IDAO dao = new ImpliDao();

    public static void main(String[] args){
        Publicacion p1 = new Publicacion("221025", "incidente en somoto", "incidente", true);
        Publicacion p2 = new Publicacion("221026", "accidente en granada", "accidente trafico", false);

        Set<Publicacion> publicaciones = new HashSet<>();
        publicaciones.add(p1);
        publicaciones.add(p2);

        anioPublicacion anioPublicacion = new anioPublicacion("2025", "Publicaciones del año 2022", publicaciones);
        p1.setAnioPublicacion(anioPublicacion);
        p2.setAnioPublicacion(anioPublicacion);

        dao.insert(anioPublicacion);
        System.out.println(p1);


    }
}

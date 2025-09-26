package run;

import dao.VisitDao;
import models.Visit;
import util.Conexion;

import java.sql.Connection;

public class Main {
    public static void main(String[] args)
    {
        Visit visita = new Visit("Antony Lacayo", "123", "lacayo@gmail.com", "DGarcia", "Consulta");
        System.out.println(visita.toString());

        VisitDao dao = new VisitDao();

        for (Visit v : dao.obtenerVisitas()) {
            System.out.println(v);
            System.out.println("==================================================");
        }

    }
}

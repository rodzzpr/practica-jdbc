package interfaces;

import models.Visit;
import java.util.ArrayList;

public interface IVisit {
    void agregar(Visit visita);
    ArrayList<Visit> obtenerVisitas();
}


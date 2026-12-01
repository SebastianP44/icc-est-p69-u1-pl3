package controllers;

import java.util.List;
import java.util.Objects;

import models.Incidente;

public class IncidenteController {
    public List<Incidente> sort(List<Incidente> incidentes) {
        incidentes.sort(null);
        return incidentes;
    }

    public int busquedaBinaria(List<Incidente> incidentes, Incidente objetivo) {
        int low = 0;
        int high = incidentes.size() -1;
        Objects.requireNonNull(incidentes);
        Objects.requireNonNull(objetivo);
        while (low <= high){
            int mid = (low + high)/2;
            if(incidentes.get(mid).compareTo(objetivo) == 0)
            return mid;
            if(incidentes.get(mid).compareTo(objetivo) > 0)
                high = mid -1;
            else
                low = mid +1;

        }
        return -1;
    }
}

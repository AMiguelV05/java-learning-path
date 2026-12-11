package ej03;

import java.util.Objects;

public class Coordenada {
    private final double latitud;
    private final double longitud;

    public Coordenada(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;

        Coordenada other = (Coordenada) obj;
        return Double.compare(other.latitud, latitud) == 0 && Double.compare(other.longitud, longitud) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitud, longitud);
    }
}

/*
            | ==  | equals | hash iguales | contains | size | println
Paso 1      |false| false  | false        | false    | 2    | ej03.Coordenada@...
Paso 2      |false| true   | false        | false    | 2    | ej03.Coordenada@...
Paso 3      |false| true   | true         | true     | 1    | ej03.Coordenada@...
Paso 4 rec. |false| true   | true         | true     | 1    | Coordenada[latitud=20.65, longitud=-103.32]
 */

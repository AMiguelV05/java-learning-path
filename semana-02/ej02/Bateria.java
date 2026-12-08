package ej02;

public class Bateria {
    private final int capacidadMah;
    private int cargaMah;

    public Bateria(int capacidadMah, int cargaMah) {
        if (!(capacidadMah > 0)) throw new IllegalArgumentException("La capacidad de la batería debe ser mayor a 0");
        if (!(0 <= cargaMah && cargaMah <= capacidadMah))
            throw new IllegalArgumentException("La batería inicial debe " +
                    "estar entre 0 y la capacidad máxima");
        this.capacidadMah = capacidadMah;
        this.cargaMah = cargaMah;
    }

    public void consumir(int mah) {
        if (mah < 0) throw new IllegalArgumentException("La cantidad a consumir debe ser 0 o mayor a 0");

        cargaMah = Math.max((cargaMah - mah), 0);
    }

    public void cargar(int mah) {
        if (mah < 0) throw new IllegalArgumentException("La cantidad a cargar debe ser 0 o mayor a 0");

        if (capacidadMah - cargaMah >= mah) cargaMah += mah;
        else cargaMah = capacidadMah;
    }

    public double getPorcentaje() {
        return (cargaMah * 100.0) / capacidadMah;
    }

    public boolean estaBaja() {
        return getPorcentaje() < 15;
    }

    @Override
    public String toString() {
        return String.format("Batería[%d/%d mAh, %.1f%%]", cargaMah, capacidadMah, getPorcentaje());
    }
}

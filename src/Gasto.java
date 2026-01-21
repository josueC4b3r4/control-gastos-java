public class Gasto {
    private final String descripcion;
    private final double monto;
    private final String categoria;

    public Gasto(String descripcion, double monto, String categoria) {
        this.descripcion = descripcion;
        this.monto = monto;
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public String getCategoria() {
        return categoria;
    }

    // Para guardar en archivo .txt (formato: descripcion|monto|categoria)
    public String toFileLine() {
        return descripcion + "|" + monto + "|" + categoria;
    }

    // Para leer desde archivo .txt
    public static Gasto fromFileLine(String line) {
        String[] partes = line.split("\\|");
        if (partes.length != 3) return null;

        String desc = partes[0].trim();
        String cat = partes[2].trim();

        double monto;
        try {
            monto = Double.parseDouble(partes[1].trim());
        } catch (NumberFormatException e) {
            return null;
        }

        if (desc.isEmpty() || cat.isEmpty()) return null;
        return new Gasto(desc, monto, cat);
    }

    @Override
    public String toString() {
        return descripcion + " - $" + monto + " (" + categoria + ")";
    }
}

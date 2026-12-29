/** Um dispositivo do inventário (notebook, desktop, celular...). */
public class Device {
    private final String patrimonio;
    private final String tipo;
    private final String usuario;
    private final String sistemaOperacional;
    private final String status;

    public Device(String patrimonio, String tipo, String usuario,
                  String sistemaOperacional, String status) {
        this.patrimonio = patrimonio;
        this.tipo = tipo;
        this.usuario = usuario;
        this.sistemaOperacional = sistemaOperacional;
        this.status = status;
    }

    public String getPatrimonio() { return patrimonio; }
    public String getTipo() { return tipo; }
    public String getUsuario() { return usuario; }
    public String getSistemaOperacional() { return sistemaOperacional; }
    public String getStatus() { return status; }

    /** Linha CSV simples (campos sem vírgula, por simplicidade do estudo). */
    public String toCsv() {
        return String.join(",", patrimonio, tipo, usuario,
                           sistemaOperacional, status);
    }

    public static Device fromCsv(String linha) {
        String[] campos = linha.split(",", -1);
        if (campos.length != 5) {
            throw new IllegalArgumentException("Linha inválida: " + linha);
        }
        return new Device(campos[0].trim(), campos[1].trim(),
                          campos[2].trim(), campos[3].trim(),
                          campos[4].trim());
    }

    @Override
    public String toString() {
        return patrimonio + " | " + tipo + " | " + usuario + " | "
                + sistemaOperacional + " | " + status;
    }
}

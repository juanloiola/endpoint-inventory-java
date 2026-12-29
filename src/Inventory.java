import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/** Coleção de dispositivos com persistência em arquivo CSV. */
public class Inventory {
    private final List<Device> devices = new ArrayList<>();

    /** Adiciona; patrimônio duplicado é rejeitado. */
    public boolean add(Device device) {
        boolean existe = devices.stream().anyMatch(
                d -> d.getPatrimonio().equalsIgnoreCase(device.getPatrimonio()));
        if (existe) {
            return false;
        }
        devices.add(device);
        return true;
    }

    public boolean remove(String patrimonio) {
        return devices.removeIf(
                d -> d.getPatrimonio().equalsIgnoreCase(patrimonio));
    }

    /** Busca por trecho em patrimônio, tipo, usuário, SO ou status. */
    public List<Device> search(String termo) {
        String busca = termo.toLowerCase(Locale.ROOT);
        return devices.stream()
                .filter(d -> d.toString().toLowerCase(Locale.ROOT)
                        .contains(busca))
                .collect(Collectors.toList());
    }

    public List<Device> list() {
        return new ArrayList<>(devices);
    }

    public void save(Path arquivo) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add("patrimonio,tipo,usuario,sistema_operacional,status");
        for (Device device : devices) {
            linhas.add(device.toCsv());
        }
        Files.write(arquivo, linhas, StandardCharsets.UTF_8);
    }

    public static Inventory load(Path arquivo) throws IOException {
        Inventory inventory = new Inventory();
        if (!Files.exists(arquivo)) {
            return inventory;
        }
        List<String> linhas = Files.readAllLines(arquivo,
                                                  StandardCharsets.UTF_8);
        for (int i = 1; i < linhas.size(); i++) { // pula o cabeçalho
            if (!linhas.get(i).isBlank()) {
                inventory.add(Device.fromCsv(linhas.get(i)));
            }
        }
        return inventory;
    }
}

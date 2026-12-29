import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Inventário de endpoints em linha de comando.
 *
 * Uso:
 *   java -cp out Main add PAT-001 notebook juan Windows11 ativo
 *   java -cp out Main list
 *   java -cp out Main search juan
 *   java -cp out Main remove PAT-001
 * Os dados ficam em inventario.csv, na pasta atual.
 */
public class Main {
    private static final Path ARQUIVO = Paths.get("inventario.csv");

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Comandos: add | list | search | remove");
            return;
        }
        Inventory inventory = Inventory.load(ARQUIVO);
        switch (args[0]) {
            case "add":
                if (args.length != 6) {
                    System.out.println(
                        "Uso: add <patrimonio> <tipo> <usuario> <so> <status>");
                    return;
                }
                Device device = new Device(args[1], args[2], args[3],
                                           args[4], args[5]);
                System.out.println(inventory.add(device)
                        ? "Adicionado: " + device
                        : "Patrimônio já existe: " + args[1]);
                inventory.save(ARQUIVO);
                break;
            case "list":
                imprimir(inventory.list());
                break;
            case "search":
                if (args.length != 2) {
                    System.out.println("Uso: search <termo>");
                    return;
                }
                imprimir(inventory.search(args[1]));
                break;
            case "remove":
                if (args.length != 2) {
                    System.out.println("Uso: remove <patrimonio>");
                    return;
                }
                System.out.println(inventory.remove(args[1])
                        ? "Removido: " + args[1]
                        : "Não encontrado: " + args[1]);
                inventory.save(ARQUIVO);
                break;
            default:
                System.out.println("Comando desconhecido: " + args[0]);
        }
    }

    private static void imprimir(List<Device> devices) {
        if (devices.isEmpty()) {
            System.out.println("(nenhum dispositivo)");
        }
        devices.forEach(System.out::println);
    }
}

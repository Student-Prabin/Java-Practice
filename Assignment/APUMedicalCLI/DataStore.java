import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.Function;

public class DataStore<T extends Entity> {
    private final Path path;
    private final Map<String, T> items = new LinkedHashMap<>();

    public DataStore(String file, Function<String[], T> parser) {
        path = Paths.get(file);
        try {
            if (Files.exists(path))
                for (String line : Files.readAllLines(path))
                    if (!line.isBlank()) {
                        T item = parser.apply(line.split("\\|", -1));
                        items.put(item.id(), item);
                    }
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }

    public T get(String id) { return items.get(id); }
    public List<T> all() { return new ArrayList<>(items.values()); }
    public void put(T item) { items.put(item.id(), item); save(); }
    public void remove(String id) { items.remove(id); save(); }

    public String nextId(String prefix) {
        int max = 0;
        for (String id : items.keySet())
            if (id.startsWith(prefix)) max = Math.max(max, Integer.parseInt(id.substring(prefix.length())));
        return prefix + (max + 1);
    }

    public void save() {
        List<String> lines = new ArrayList<>();
        for (T item : items.values()) lines.add(String.join("|", item.fields()));
        try { Files.write(path, lines); }
        catch (IOException e) { throw new UncheckedIOException(e); }
    }
}

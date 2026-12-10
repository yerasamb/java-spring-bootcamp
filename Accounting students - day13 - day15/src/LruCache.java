import java.util.LinkedHashMap;
import java.util.Map;

public class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LruCache(int capacity) {
        // true = порядок по обращению: get переносит элемент в "свежие".
        // При false get порядок не меняет → выкидывается тот, кого раньше ДОБАВИЛИ,
        // а не тот, кого давно не трогали (в демо выкинули X, хотя только что читали X).
        super(16, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}
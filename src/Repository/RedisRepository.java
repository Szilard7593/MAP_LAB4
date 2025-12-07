package Repository;

import Entitati.Entitate;
import Exceptii.IdDuplicatExceptie;
import com.google.gson.Gson;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import java.util.ArrayList;
import java.util.Set;

public class RedisRepository<T extends Entitate> extends Repo<T> {
    private final JedisPool jedisPool;
    private final Class<T> type;
    private final Gson gson;
    private final String tableName;

    public RedisRepository(Class<T> type) {
        this.type = type;
        // Connect to local Redis on standard port 6379
        this.jedisPool = new JedisPool("localhost", 6379);
        this.gson = new Gson();
        // We use a prefix for keys, e.g., "Produs:1", "Produs:2"
        this.tableName = type.getSimpleName();
    }

    @Override
    public void addElement(T element) throws IdDuplicatExceptie {
        try (Jedis jedis = jedisPool.getResource()) {
            String key = tableName + ":" + element.getID();

            if (jedis.exists(key)) {
                throw new IdDuplicatExceptie("Elementul cu ID " + element.getID() + " exista deja.");
            }

            // Convert object -> JSON String
            String jsonValue = gson.toJson(element);
            jedis.set(key, jsonValue);
        }
    }

    @Override
    public void deleteElementById(int id) {
        try (Jedis jedis = jedisPool.getResource()) {
            String key = tableName + ":" + id;
            jedis.del(key);
        }
    }

    @Override
    public void updateElement(T element) {
        try (Jedis jedis = jedisPool.getResource()) {
            String key = tableName + ":" + element.getID();
            // In Redis, "Update" is just "Set" again (overwrite)
            String jsonValue = gson.toJson(element);
            jedis.set(key, jsonValue);
        }
    }

    @Override
    public T findById(int id) {
        try (Jedis jedis = jedisPool.getResource()) {
            String key = tableName + ":" + id;
            String json = jedis.get(key);

            if (json == null) return null;

            // Convert JSON String -> Object
            return gson.fromJson(json, type);
        }
    }

    @Override
    public ArrayList<T> getAll() {
        ArrayList<T> list = new ArrayList<>();
        try (Jedis jedis = jedisPool.getResource()) {
            // Find all keys starting with "Produs:*"
            Set<String> keys = jedis.keys(tableName + ":*");

            for (String key : keys) {
                String json = jedis.get(key);
                if (json != null) {
                    list.add(gson.fromJson(json, type));
                }
            }
        }
        return list;
    }

    @Override
    public int size() {
        try (Jedis jedis = jedisPool.getResource()) {
            return (int) jedis.keys(tableName + ":*").size();
        }
    }
}
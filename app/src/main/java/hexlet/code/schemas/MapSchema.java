package hexlet.code.schemas;

import java.util.HashMap;
import java.util.Map;

public class MapSchema extends BaseSchema<Map<String, ?>> {


  public MapSchema required() {
    this.required = true;
    return this;
  }

  public MapSchema sizeof(int size) {
    addCheck("sizeof", value -> value.size() == size);
    return this;
  }


  public <T> MapSchema shape(Map<String, BaseSchema<T>> schemas) {
    addCheck(
            "shape",
            value -> {
              for (Map.Entry<String, BaseSchema<T>> entry : schemas.entrySet()) {
                String key = entry.getKey();
                BaseSchema<T> schema = entry.getValue();
                if (!schema.isValid((T) value.get(key))) { // <--- ЗДЕСЬ БУДЕТ ОШИБКА
                  return false;
                }
              }
              return true;
            });
    return this;
  }
}

package hexlet.code.schemas;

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

  // Принимаем ровно то, что передаёт тест (сырой BaseSchema)
  @SuppressWarnings({"unchecked", "rawtypes"})
  public <T> MapSchema shape(Map<String, BaseSchema<T>> schemas) {
    addCheck(
        "shape",
        value -> {
          for (Map.Entry<String, BaseSchema<T>> entry : schemas.entrySet()) {
            String key = entry.getKey();
            BaseSchema<T> schema = entry.getValue();

            // Приводим schema к сырому типу, чтобы компилятор не искал capture of ?
            BaseSchema rawSchema = schema;

            if (!rawSchema.isValid(value.get(key))) {
              return false;
            }
          }
          return true;
        });
    return this;
  }
}

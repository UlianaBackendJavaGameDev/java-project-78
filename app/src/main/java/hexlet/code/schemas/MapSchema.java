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

  // Принимаем сырой Map, как в тестах
  @SuppressWarnings({"unchecked", "rawtypes"})
  public MapSchema shape(Map<String, BaseSchema> schemas) {
    addCheck(
        "shape",
        value -> {
          // Явно приводим к Map.Entry с сырым типом, чтобы не было ошибок
          for (Map.Entry<String, BaseSchema> entry : schemas.entrySet()) {
            String key = entry.getKey();
            BaseSchema schema = entry.getValue();

            // Сырой тип schema -> isValid(Object) -> компилируется
            if (!schema.isValid(value.get(key))) {
              return false;
            }
          }
          return true;
        });
    return this;
  }
}

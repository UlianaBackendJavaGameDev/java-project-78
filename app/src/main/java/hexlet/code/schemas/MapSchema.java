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

  // ВОТ ОНА — ВОЛШЕБНАЯ СИГНАТУРА
  // Мы не используем <T> в сигнатуре метода, а используем <?> прямо в Map
  @SuppressWarnings({"unchecked", "rawtypes"})
  public MapSchema shape(Map<String, ? extends BaseSchema<?>> schemas) {
    addCheck(
        "shape",
        value -> {
          for (Map.Entry<String, ? extends BaseSchema<?>> entry : schemas.entrySet()) {
            String key = entry.getKey();
            BaseSchema<?> schema = entry.getValue();

            // Приводим к сырому типу, чтобы isValid(Object) сработал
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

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

  // МАГИЯ: Принимаем любой Map, даже сырой, без дженериков
  @SuppressWarnings({"unchecked", "rawtypes"})
  public MapSchema shape(Map schemas) {
    addCheck(
        "shape",
        value -> {
          // Приводим к Map.Entry с сырыми типами, чтобы не было ошибок
          for (Object obj : schemas.entrySet()) {
            Map.Entry entry = (Map.Entry) obj;
            String key = (String) entry.getKey();
            BaseSchema schema = (BaseSchema) entry.getValue();

            // Вызываем isValid, передавая Object. Сырой тип это проглотит.
            if (!schema.isValid(value.get(key))) {
              return false;
            }
          }
          return true;
        });
    return this;
  }
}

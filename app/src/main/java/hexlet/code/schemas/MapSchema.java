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
  public MapSchema shape(Map<String, BaseSchema> schemas) {
    addCheck(
            "shape",
            value -> {
              // Явно приводим к Map.Entry с сырым типом, чтобы компилятор не искал дженерики
              for (Map.Entry<String, BaseSchema> entry : schemas.entrySet()) {
                String key = entry.getKey();
                BaseSchema schema = entry.getValue();

                // Теперь schema — это сырой тип, его isValid принимает Object.
                // Передаём value.get(key), и это скомпилируется без ошибок!
                if (!schema.isValid(value.get(key))) {
                  return false;
                }
              }
              return true;
            });
    return this;
  }
}
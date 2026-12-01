# Валидатор данных (Java)

[![hexlet-check](https://github.com/UlianaBackendJavaGameDev/java-project-78/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/UlianaBackendJavaGameDev/java-project-78/actions)

Создание собственной библиотеки для проверки корректности (валидации) данных – отличный способ прокачать навыки проектирования кода, в особенности, объектно-ориентированной архитектуры. Создание правильных иерархий классов, расширяемая архитектура, применение принципов SOLID, использование fluent-интерфейса – все это предстоит делать в проекте

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://asciinema.org/a/NtQ6xBownxYFN2H8WEffvtcS1

## Стек

- Java

## Установка

<!-- Опишите установку: клонирование, зависимости, переменные окружения -->

```bash
git clone https://github.com/UlianaBackendJavaGameDev/java-project-78.git
cd java-project-78
```

## Использование


Библиотека предоставляет fluent-интерфейс для создания схем валидации данных.

### Пример валидации строки

```java
import hexlet.code.Validator;
import hexlet.code.schemas.StringSchema;

public class Example {
    public static void main(String[] args) {
        Validator v = new Validator();

        StringSchema schema = v.string()
            .required()
            .minLength(5);

        System.out.println(schema.isValid("Hexlet")); // true
        System.out.println(schema.isValid("Hex"));    // false
        System.out.println(schema.isValid(null));     // false
    }
}

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.

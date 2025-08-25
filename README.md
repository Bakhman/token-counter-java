# token-counter-java

Точный подсчёт токенов для текстов на русском и английском с помощью [`jtokkit`](https://github.com/knuddelsgmbh/jtokkit) (совместим с токенизатором `cl100k_base`, используемым в GPT-4/3.5/5).

## Требования
- Java 17+
- Maven 3.8+

## Сборка и запуск
```bash
mvn -q -e -DskipTests package
mvn exec:java

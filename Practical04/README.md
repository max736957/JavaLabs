Практична робота №4. Багатопоточність

Система обробки замовлень одягу та електроніки. Використано Generics, Lombok @Builder, JavaFaker, лямбда-вирази, посилання на методи, ExecutorService і потокобезпечну колекцію.

Модулі: order-processing, order-storage, order-threads. Замовлення зберігаються в пам'яті під час роботи програми.

Для запуску потрібні JDK 17 і Maven. Відкрити кореневий pom.xml в IntelliJ IDEA та запустити Main.java з модуля order-threads.

Запуск через термінал у папці Practical04 (Windows):

```
mvn clean package
java --module-path "order-threads/target/order-threads-1.0-SNAPSHOT.jar;order-threads/target/dependency" -m order.threads/shop.threads.Main
```

У Linux/macOS замінити крапку з комою в module-path на двокрапку.

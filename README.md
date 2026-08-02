[![ci.yml](https://github.com/dankts/devtools/actions/workflows/ci.yml/badge.svg)](https://github.com/dankts/devtools/actions/workflows/ci.yml)

##  Quick Start
./gradlew run - запуск программы

./gradlew test - запуск тестов

##  Описание пакета ru.mentee.power
Все классы находятся в данном пакете:

ProgressDemo.java - главный класс, который содержит метод main(), которые явлется точкой запуска программы.

MenteeProgress.java - record, для представления прогресса менти

## Таблица полей record `MenteeProgress`

| Поле                  | Тип     | Описание                                                        |
|-----------------------|---------|-----------------------------------------------------------------|
| `menteeName`          | String  | Имя студента.                                                   |
| `sprintNumber`        | int     | Номер текущего спринта.                                         |
| `plannedHoursPerWeek` | int     | Количество часов, запланированных студентом на спринт (неделя). |

## Правило веток: feature/DVT-X

`master` - ветка со стабильной версией проекта, прямые коммиты запрещены

`feature/DVT-X` - новая разработка ведется в отдельных ветках, которые создаются от `master`, эти изменения не влияют на стабильную версию проекта


**Правило именования**: Название ветки должно следовать формату `feature/DVT-X`, где `X` — это номер урока.

## Git локальный цикл: шаги и команды

1. git init - инициализация репозитория
2. git status - проверка состояния
3. git add - добавление в staging
4. git commit - фиксация изменений
5. git branch - создание веток
6. git log - просмотр истории

## Сценарий ручной проверки DVT-6
### Запуск приложения
1. Откройте Gradle Tool Window (View → Tool Windows → Gradle)
2. Выполните: devtools → Tasks → application → run
3. Ожидаемый вывод в Run Tool Window: Суммарно: пройдено 25 из 36 уроков, осталось 11 уроков
### Запуск тестов
1. Откройте Gradle Tool Window
2. Выполните: devtools → Tasks → verification → test
3. Ожидаемый вывод: BUILD SUCCESSFUL, все тесты зелёные
### Отладка через Debug
1. Установите breakpoint на строке цикла while в ProgressTracker.calculateProgress
2. Запустите Debug: кликните правой кнопкой на main → Debug 'ProgressTracker.main()'
3. Используйте Step Over (F8) для прохождения итераций
4. Проверьте Variables: index, remainingTotal должны изменяться корректно
5. Используйте Evaluate Expression (Alt+F8): вычислите remainingTotal * 2
6. Ожидаемый результат Evaluate: 14 (для completedTotal=5, totalTotal=12)
### Что делать при ошибках
1. Если вывод некорректен: проверьте логику цикла через Debug
2. Если тесты красные: откройте вывод теста, найдите AssertionError, скорректируйте метод
3. 3Если Debug не останавливается: убедитесь, что breakpoint установлен (красный кружок)

### Кодстайл-гайд проекта devtools

#### 1. Именование методов: camelCase
До: `public void add_student(Student s) { }`

После: `public void addStudent(Student student) { }`

Почему: Java Convention требует camelCase для методов. 

Источник: https://google.github.io/styleguide/javaguide.html#s5.3-camel-case

#### 2. Пробелы после if/for/while
До: `if(condition) {`

После: `if (condition) {`

Почему: улучшает читаемость, отделяет ключевое слово от выражения.

Источник: Oracle Code Conventions — Whitespace

#### 3. Длина строки: максимум 120 символов
До: `public List getStudentsFromSpecificCityWithVeryLongName...`

После: `public List getStudentsByCity(String city) {`

Почему: длинные строки затрудняют чтение в редакторе и при code review

Источник: https://google.github.io/styleguide/javaguide.html#s4.4-column-limit

#### 4. Порядок импортов
До: ` import java.util.List; import java.util.ArrayList; import java.io.File`

После: `import java.io.File; import java.util.ArrayList; import java.util.List;`

Почему: алфавитный порядок упрощает поиск импортов.\

Источник: IntelliJ IDEA → Code → Optimize Imports

#### 5. Фигурные скобки для if
До: `if (condition) doSomething()`

После: `if (condition) { doSomething(); }`

Почему: скобки обязательны даже для однострочных блоков

Источник: https://google.github.io/styleguide/javaguide.html#s4.1.1-braces-always-used

## Code Review Checklist

### Функциональность
- [ ] Код решает поставленную задачу полностью
- [ ] Обработаны граничные случаи (null, пустые данные, экстремальные значения)
- [ ] Обработка ошибок реализована корректно

### Тесты
- [ ] Добавлены тесты для нового функционала
- [ ] Все тесты проходят локально: ./gradlew test
- [ ] Покрыты позитивные и негативные сценарии
- [ ] JaCoCo coverage >= 80% для нового кода

### Читаемость и стиль
- [ ] Имена переменных, методов и классов отражают назначение
- [ ] Нет дублирования кода (DRY)
- [ ] Checkstyle проходит без ошибок: ./gradlew checkstyleMain
- [ ] Нет закомментированного кода или отладочного вывода (System.out.println)

### Документация
- [ ] README обновлён (если добавлена новая функциональность)
- [ ] Публичные методы имеют JavaDoc (если применимо)
- [ ] Runbook обновлён (если изменились команды)

### Производительность и безопасность
- [ ] Нет очевидных проблем производительности
- [ ] Нет хардкода паролей, токенов или конфиденциальных данных


## Примеры Code Review комментариев

### Конструктивные комментарии

**Проблема:** в методе calculateProgress (строка 12), при возвращении объекта Integer может быть null
**Почему это важно:** приложение может упасть c NullPointerException
**Предложение:** сделать проверку через if или же обернуть в Optional<

Почему хорошо: Конкретно указывает строку, объясняет проблему и подталкивает на правильное решение


**Проблема:** название метода do(строка 32) обобщенное
**Почему это важно:** другим разработчиком в команде понадобится время чтобы разобраться
**Предложение:** переименовать 'do' в sendMessage

Почему хорошо: Конкретно указывает строку, объясняет принцип командной разработки

### Плохие комментарии

1. Код ужасен, ты сделал абсолютно неправильно на 32 строке, подумай как можно исправить

Почему плохо: Атакует автора, токсик комментарий, не объясняет саму проблему


2. Ты где учился вообще? сделай как тебя учили и не задавай глупых вопросов

Почему плохо: унижающий тон, не указана где ошибка, не приемлемый комментарий

## Результаты само-ревью DVT-9

**Проблема:** нет Git Action Badge в README
**Почему это важно:** пользователи и ревьюверы не видят статус сборки
**Предложение:** добавить badge через markdown 

**Проблема:** в ci.yml (строка 17) указана не существующая версия
**Почему это важно:** action/checkout не сможет запуститься
**Предложение:** использоваться существующую версию, на данные момент v7

**Проблема:** в ci.yml (строка 30) чек стайл не затрагивает тесты
**Почему это важно:** checkstyle должен полностью проходить по всему проекту, чтобы отсутствовали ошибки стиля
**Предложение:** добавить в строку checkstyleTest

## Информационный поиск — результаты DVT-11

### Запросы и источники

| № | Запрос                      | Операторы                                                   | Официальный источник                                                                           | Альтернатива                                                                                 | Статус | Дата       |
|---|-----------------------------|-------------------------------------------------------------|------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------|--------|------------|
| 1 | Find Lombok                 | site: maven.org "lombok" OR site:mvnrepository.com "lombok" | https://mvnrepository.com/artifact/org.projectlombok/lombok/1.18.46                            | https://central.sonatype.com/artifact/org.projectlombok/lombok/1.18.46                       | 200    | 02.08.2026 |
| 2 | Java Stream API             | site:docs.oracle.com "stream api" intitle:api               | https://docs.oracle.com/en/cloud/saas/cx-unity/cx-unity-develop/docs/api/stream/stream-api.htm | https://docs.oracle.com/en/graalvm/enterprise/20/docs/examples/java-simple-stream-benchmark/ | 200    | 02.08.2026 |
| 3 | Горячие клавиши ItelenjIDEA | site:www.jetbrains.com/help "keymap"                        | https://www.jetbrains.com/help/idea/settings-keymap.html                                       | https://gist.github.com/dkim/4e2ad23ab4637334b3af43d39c686ade                                | 200    | 02.08.2026 |

### AI-промпты и сравнение

#### Промпт 1: План решения
**Задача**: Реализовать метод в классе StudentList, который принимает название города и возвращает список студентов  
**Контекст**: Java 25, Gradle, уже естьrecord Student и класс StudentList  
**Ограничения**: нельзя использовать StreamAPI  
**Что нужно**: Требуется чтобы метод возвращал список студентов, у которых совпадает название города с принимаем аргументом   
в методе. НЕ пиши код — реализую сам.  
**Критерии успеха**: чтобы метода учитывал все возможные ошибки  

**AI-1 (DeepSeek):**
1. Проверить city на null → вернуть пустой список
2. Проверить внутренний список студентов на null → вернуть пустой список
3. Создать пустой ArrayList для результата
4. Циклом пройти по всем студентам
5. Для каждого: сравнить student.city() с city через equalsIgnoreCase() (защитившись от null у студента)
6. При совпадении — добавить
7. Вернуть результат

**AI-2 (YandexGPT):**
1. Проверить входной параметр «город»: обработать null, пустые строки и строки из одних пробелов (например, через trim()).
2. Определить поведение при некорректном вводе: вернуть пустой список либо выбросить исключение — зафиксировать выбор в документации.
3. Убедиться, что внутренний список студентов в StudentList инициализирован и не равен null.
4. Пройти циклом по списку студентов (без StreamAPI), сравнивая город каждого студента с переданным значением.
5. При совпадении добавлять студента в результирующий список.
6. Учесть регистр при сравнении (решить, нужно ли игнорировать различия в регистре, и реализовать соответствующий подход).
7. Вернуть итоговый список; покрыть краевые случаи тестами (нет студентов, все совпадают, частичное совпадение, некорректный ввод).

**Сравнение:** Оба AI предлагают одинаковое логическое решение данной задачи, они указывают оба на проверку NULL входного
параметра. Соблюдают ограничение в промпте, отказ от Stream API. YandexGPT более детально описал обработку пустой строки
и если произойдет некорректный ввод. Так же Yandex предложил покрыть тестами.

#### Промпт 2: Проверка кода
**Код для проверки:**  
`public List<Student> getStudentsByCity(String cityName) {
List<Student> result = new ArrayList<>();
for (Student student : students) {
if (student.city().equals(cityName)) {
result.add(student);
}
}
return result;
}`  

**AI-1 (DeepSeek):**
1. Логические ошибки (null, граничные случаи)
   ❌ NPE при cityName = null — null.equals() вызовет исключение

❌ NPE при student.city() = null — null.equals() вызовет исключение

⚠️ Регистрозависимость — "Moscow" ≠ "moscow"

⚠️ Пустая строка — вернет студентов с пустым городом (может быть неожиданно)

Исправление: Используйте Objects.equals(student.city(), cityName) вместо equals(). При необходимости добавьте equalsIgnoreCase().

2. Java Code Conventions
   ❌ Нет пробела после if — должно быть if (условие)

⚠️ Нет аннотаций — добавьте @Nullable или @NotNull для документации

Исправление: if (Objects.equals(...)) {

3. Производительность
   ❌ O(n) при каждом вызове — для больших списков медленно

⚠️ Создается новый список — ок, но можно вернуть неизменяемый

Исправление: Для частых вызовов создайте Map<String, List<Student>> с группировкой по городам (O(1)).

Главное исправление (самое важное):
java
// Было (опасно):
if (student.city().equals(cityName))

// Стало (безопасно):
if (Objects.equals(student.city(), cityName))
Это одно изменение решает обе проблемы с NPE.

**AI-2 (YandexGPT):**

### Выявленные проблемы

#### Логические ошибки и граничные случаи
- **Отсутствие проверки на `null` для параметра `cityName`**. При передаче `null` произойдёт `NullPointerException` из‑за вызова `cityName.equals(...)`.
- **Чувствительность сравнения строк к регистру и пробелам**. Значения «Москва» и «москва» либо «Москва » не будут считаться равными.
- **Нет обработки случая, когда `student.city()` возвращает `null`**. Это также приведёт к `NullPointerException`.

#### Рекомендации по исправлению
1. **Добавить проверку на `null` для `cityName`**:
    - либо возвращать пустой список;
    - либо выбрасывать `IllegalArgumentException` — в зависимости от требуемой семантики метода.
2. **Унифицировать сравнение городов**:
    - решить, нужно ли игнорировать регистр и обрезать пробелы;
    - при необходимости использовать `trim()` и `equalsIgnoreCase()`, не забывая про обработку `null` после обрезки;
    - альтернативно — использовать `Objects.equals(student.city(), cityName)` для безопасного сравнения с учётом возможных `null`.
3. **Обработать случай `student.city() == null`**:
    - явно исключить таких студентов из результата либо задокументировать текущее поведение.

---

### Соответствие Java Code Conventions

- **Имя переменной `result` допустимо, но можно улучшить читаемость**: рекомендуется использовать более описательные имена, например, `studentsByCity` или `filteredStudents`.
- **В остальном стиль соответствует соглашениям**: корректные отступы, названия и структура метода.

---

### Производительность

- **Текущая сложность — O(n)**. Это оптимально для линейного поиска без дополнительных структур данных.
- **Для частых запросов по разным городам** можно рассмотреть построение индекса (например, `Map<String, List<Student>>` по городам), чтобы ускорить повторные вызовы. Это потребует дополнительной памяти и синхронизации при изменении списка студентов.
- **Создание нового `ArrayList` при каждом вызове — корректное поведение** для метода, возвращающего новый список.

---

### Дополнительные рекомендации

- **Защита от внешних изменений**: если важно предотвратить модификацию возвращаемого списка извне, можно обернуть результат в неизменяемую коллекцию: `return Collections.unmodifiableList(result);`.
- **Документация**: добавить JavaDoc с описанием:
    - поведения метода при передаче `null`;
    - правил сравнения городов (учёт регистра, пробелов);
    - семантики возвращаемого значения.

**Сравнение:** Оба AI указывают на выявленные NPE в коде, так же указали на регистрозависимость в коде.
Оба указали на одинаковую оценку производительности O(n). Предложили использовать Object(equals). DeepSeek предложил
добавить аннотации. YandexGPT указал на проблему пробелов и предложил использовать `trim()`. YandexGPT раскритиковал
имя переменной и предложил другие названия. YandexGPT более обширно сделал ревью кода.

## Технологический стек проекта

### Языки и платформы
- Java 25 LTS — основной язык
- Gradle (через Gradle Wrapper) — система сборки

### Инструменты качества кода
- Checkstyle — статический анализ стиля (config/checkstyle/checkstyle.xml, ./gradlew checkstyleMain)
- JUnit 5 — тесты (./gradlew test)

### CI/CD
- GitHub Actions — Checkstyle и тесты на каждый коммит (.github/workflows/)

### Правила кода
- Стиль: Google Java Style (через Checkstyle)
- Коммиты: Conventional Commits (feat:, fix:, docs:)
- Ветки: feature/DVT-X, master — основная; PR обязателен для слияния

## Личный глоссарий терминов Dev Tools

### Категория: Java-экосистема
#### JDK — Java Development Kit
**Определение:** Development environment for building Java applications; includes javac, jar, javadoc.
**Контекст:** нужен для компиляции кода в байт-код и сборки проекта.
**Пример:** java -version проверяет версию; в IDEA Project SDK указывает на установленный JDK.
**Источник:** https://docs.oracle.com/en/java/javase/

#### JRE — Java Runtime Environment
**Определение:** Layer that providers the minimum requirements for executing JVP apps
**Контекст:** нужен для запуска скомпилированных Java программ на компьютере пользователя
**Пример:**  java -jar App.jar запускает приложение
**Источник:** https://docs.oracle.com/en/java/javase/

#### JVM — Java Runtime Environment
**Определение:** Layer that providers the minimum requirements for executing JVP apps
**Контекст:** нужен для запуска скомпилированных Java программ на компьютере пользователя
**Пример:**  java -jar App.jar запускает приложение
**Источник:** https://docs.oracle.com/en/java/javase/

#### JVM — Java Virtual Machine
**Определение:** Engine that executes Java bytecode and providers runtime environment with memory
management and platform independence
**Контекст:** интерпретирует или компилирует байт-код в машинный код
**Пример:**  java -jar App.jar запускает JVM, опции -Xmx512m задают размер памяти
**Источник:** https://docs.oracle.com/en/java/javase/

### Категория: Инструменты разработки
#### Git — Git
**Определение:** Version control system that tracks changes in source code
**Контекст:** используется для управления версиями кода, отслеживанием изменений, работа в команде при помощи веток
**Пример:**  git init создает репозиторий, git commit -m "text..." сохраняет изменения, git push отправляет изменения в
удаленный репозиторий
**Источник:** https://git-scm.com/docs

#### IDE - Integrated Development Environment
**Определение:** Software app for software development, code editor, debugger, and build tools
**Контекст:** объединяет инструменты разработки в одной программе: написание кода, отладка, изменения кода, компиляция, 
рефакторинг
**Пример:** IntelliJ Idea, VS Code
**Источник:** https://www.jetbrains.com/idea/

#### SDK - Software Development Kit
**Определение:** A collection of tools, libraries, docs, and code samples that developers use to create apps 
**Контекст:** предоставляет все необходимое для разработки под определенную платформу. API, компиляторы, примеры кода
**Пример:** Android SDK, AWS SDK, Spriing
**Источник:** https://www.oracle.com/java/technologies/

#### Gradle Wrapper - Gradle Wrapper
**Определение:** A script that invokes a declared version of Gradle, downloading it automatically
if necessary, to standardize builds across different environments
**Контекст:** рекомендуемый способ выполнения сборки Gradle, вместо установленного Gradle использует скрипт, который 
гарантирует, что все разработчики и CI-серверы используют одну и туже версию Gradle
**Пример:** ./gradlew build - запускает сборку, автоматически скачивая нужную версию при первом использовании. 
**Источник:** https://docs.gradle.org/current/userguide/gradle_wrapper.html

#### Build Tool - Build Tool
**Определение:** Automates compiling, testing, packaging and dependency management
**Контекст:** преобразует код в готовый артефакт, подтягивает библиотеки из репозиториев
**Пример:** Gradle (./gradlew build) или Maven (mvn package)
**Источник:** https://gradle.org/

#### Checkstyle - Checkstyle
**Определение:** Tool for checking Java code against style rules.
**Контекст:** проверяет соблюдение Java Code Conventions (отступы, пробелы и т.д)
**Пример:** mvn checkstyle:check
**Источник:** https://checkstyle.sourceforge.io/

#### Debug - Debug
**Определение:**  Process of finding and fixing errors or bugs in code.
**Контекст:** позволяет выполнять код пошагово, смотреть значения переменных и ставить брейкпоинты
**Пример:** breakpoint в IDEA
**Источник:** https://www.jetbrains.com/help/idea/debugging-code.html

### Категория: Процессы и практики
#### Repository - Repository
**Определение:** Storage for source code with fill version history
**Контекст:** хранилище кода с историей изменения
**Пример:** git clone <url> - клонирует репозиторий
**Источник:** https://git-scm.com/docs

#### Commit - Commit
**Определение:** A snapshot of changes in the repository with a unique hash and message
**Контекст:** фиксирует изменения в локальное репозитории, создает точку для возврата
**Пример:** git commit -m "message"
**Источник:** https://git-scm.com/docs/git-commit

#### Branch - Branch
**Определение:** A separate line of development that diverges from main codebase
**Контекст:** позволяет разрабатывать код параллельно, не затрагивая основную ветку
**Пример:** git checkout -b new-branch - создает новую ветку и переключается на нее
**Источник:** https://git-scm.com/docs/git-branch

#### Pull Request - Pull Request
**Определение:** A request to merge changes from one branch into another
**Контекст:** прелагает изменения в репозиторий, позволяет комментировать код до слияния
**Пример:** git pr create - создание PR в GitHub
**Источник:** https://docs.github.com/en/pull-requests

#### Code Review - Code Review
**Определение:** Checking code for bugs, quality and standards before merging
**Контекст:** проверка изменений через PR, исправления замечаний
**Пример:** Комментарии в Pull Request от ревьювера
**Источник:** https://docs.github.com/en/pull-requests

#### CI/CD - Continuous Integration / Continuous Deployment
**Определение:** Practices of automating code integration, testing, and deployment
**Контекст:** автоматическая сборка при каждом коммите и автоматический деплой в окружении
**Пример:** GitHub Actions
**Источник:** https://about.gitlab.com/topics/ci-cd/

## Вопросы по сложным терминам
### Вопрос 1: В чем различие JDK - JRE - JVM?
**Задача:** понять иерархию и назначение каждого компонента, понимать, что используется для разработки, 
а что для запуска приложений
**Контекст:** встретил при настройке проекта
**Ограничения:** использование Oracle Docs и StackOverflow
**Ожидаемый результат:** JDK = JRE + инструменты - для разработчика, JRE = JVM + библиотеки классов - для запуска,
JVM = исполняет байткод - для кроссплатформенности
**Критерии успеха:** могу объяснить разницу кратко и понятно

### Вопрос 2: Что такое Pull Request и какой его механизм?
**Задача:** понять, зачем нужен PR и его жизненный цикл 
**Контекст:** встретил в проекте, научился создавать PR, создавать название и описание PR
**Ограничения:** умею создавать PR
**Ожидаемый результат:** четкое понимание жизненного цикла:
ветка с фичей - коммит - пуш в удаленный репозиторий - открытие PR на GitHub - ревью от коллег - мёрдж - удаление ветки
после слияния.
**Критерии успеха:** самостояельно создаю PR, понимаю что пушить в master напрямую нельзя

## Как называются тесты в этом проекте

В проекте используется конвенция именования тестов: `shouldРезультат_whenУсловие`

Например:
 `shouldThrowException_whenMenteeListIsEmpty` | Выброс исключения при пустом списке 


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) throws IOException {
        // Загружаем студентов из файла
        List<Student> students = loadStudents("students.txt");

        // --- ТОТ САМЫЙ ЕДИНЫЙ СТРИМ БЕЗ ПРОМЕЖУТОЧНЫХ ПЕРЕМЕННЫХ ---
        students.stream()
                // 1. Вывести в консоль каждого студента (peek не прерывает стрим)
                .peek(System.out::println)
                // 2. Получить для каждого студента список книг
                .map(Student::getBooks)
                // 3. Получить книги (разглаживаем поток списков в поток книг)
                .flatMap(List::stream)
                // 4. Отсортировать книги по количеству страниц
                .sorted((b1, b2) -> Integer.compare(b1.getPages(), b2.getPages()))
                // 5. Оставить только уникальные книги (работает благодаря equals/hashCode)
                .distinct()
                // 6. Отфильтровать книги после 2000 года
                .filter(book -> book.getYear() > 2000)
                // 7. Ограничить стрим 3 элементами
                .limit(3)
                // 8. Получить из книг годы выпуска
                .map(Book::getYear)
                // 9. Метод короткого замыкания -> возвращает Optional<Integer>
                .findFirst()
                // 10. Вывести год, либо сообщение об отсутствии
                .ifPresentOrElse(
                        year -> System.out.println("\nНайден год выпуска: " + year),
                        () -> System.out.println("\nКнига отсутствует")
                );
    }

    private static List<Student> loadStudents(String path) throws IOException {
        List<Student> result = new ArrayList<>();

        // Читаем все строки из файла
        List<String> lines = Files.readAllLines(Path.of(path));

        for (String line : lines) {
            // Пропускаем пустые строки
            if (line.isBlank()) {
                continue;
            }

            // 1. Отделяем ФИО (ищем первое вхождение " - ")
            int separatorIndex = line.indexOf(" - ");
            if (separatorIndex == -1) {
                continue; // Строка не по формату, пропускаем
            }

            String fullName = line.substring(0, separatorIndex).trim();
            String booksData = line.substring(separatorIndex + 3); // +3, т.к. длина " - "

            // 2. Разбиваем строку с книгами по точке с запятой
            String[] tokens = booksData.split(";");
            List<Book> books = new ArrayList<>();

            // 3. Идем по токенам шагом 3 (название, год, страницы)
            for (int i = 0; i < tokens.length; i += 3) {
                // На всякий случай проверяем, что данных хватает на всю тройку
                if (i + 2 < tokens.length) {
                    String title = tokens[i].trim();
                    int year = Integer.parseInt(tokens[i + 1].trim());   // trim() защищает от \r и пробелов
                    int pages = Integer.parseInt(tokens[i + 2].trim());

                    books.add(new Book(title, year, pages));
                }
            }

            // 4. Создаем студента и добавляем в общий список
            result.add(new Student(fullName, books));
        }

        return result;
    }
}
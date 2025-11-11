package KI302.Chuchvara.Lab3;

/**
 * Клас {@code MilitaryGearApp} є драйвером для демонстрації
 * функціональності класу {@link MilitaryClimbingGear}.
 *
 * @author Чучвара M.M.
 * @version 1.0
 */
public class MilitaryGearApp {

    /**
     * Головний метод для запуску демонстрації.
     *
     * @param args Аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {

        // Неможливо створити об'єкт абстрактного класу:
        // ClimbingGear test = new ClimbingGear(); // Це дасть помилку компіляції

        // Створення компонентів для військового альпініста
        Rope militaryRope = new Rope(100.0, 11.0, "статична (чорна)");
        Harness militaryHarness = new Harness("L", 550, 8); // Більше петель
        Helmet militaryHelmet = new Helmet("Олива", "Кевлар", false); // Без яскравої вентиляції

        MilitaryClimbingGear soldierGear = null; // Оголошуємо поза try для доступу в finally

        // Блок try-finally гарантує, що лог-файл буде закрито
        try {
            // Створення основного об'єкта
            soldierGear = new MilitaryClimbingGear(
                    militaryRope,
                    militaryHarness,
                    militaryHelmet,
                    "Боєць 'Михайло'",
                    "Клас IV"
            );

            // Демонстрація методів
            soldierGear.displayGearDetails(); // Перевизначений метод

            // Методи з інтерфейсу Tactical
            soldierGear.applyCamouflage("мультикам");

            // Методи з суперкласу ClimbingGear
            soldierGear.putOnHelmet();
            soldierGear.putOnHarness();
            soldierGear.tieRope();

            // Новий метод з MilitaryClimbingGear
            soldierGear.equipNightVision(true);

            System.out.println("\n--- Початок бойового завдання ---");

            // Абстрактний метод, реалізований в MilitaryClimbingGear
            soldierGear.performSafetyCheck();

            // Метод з інтерфейсу Tactical
            soldierGear.conductStealthOperation();

            System.out.println("--- Завдання виконано ---\n");

            soldierGear.equipNightVision(false);
            soldierGear.coilRope();
            soldierGear.cleanGear(); // Метод з суперкласу

        } catch (Exception e) {
            System.err.println("Під час виконання програми сталася неочікувана помилка: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Гарантоване закриття файлу логування
            if (soldierGear != null) {
                soldierGear.closeLog();
            }
        }
    }
}
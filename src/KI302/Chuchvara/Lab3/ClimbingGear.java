package KI302.Chuchvara.Lab3;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Абстрактний клас {@code ClimbingGear} представляє базовий набір
 * спорядження альпініста.
 * Він включає мотузку, обв'язку, каску та ім'я власника.
 * Клас веде журнал своїх дій у файл "log.txt".
 *
 * @author Чучвара M.M.
 * @version 2.0 (Оновлено для Лаб. 3)
 */
public abstract class ClimbingGear {
    // Змінено з private на protected для доступу в підкласах
    protected Rope rope;
    protected Harness harness;
    protected Helmet helmet;
    protected String ownerName;
    protected PrintWriter logWriter;

    /**
     * Конструктор за замовчуванням.
     */
    public ClimbingGear() {
        this.rope = new Rope();
        this.harness = new Harness();
        this.helmet = new Helmet();
        this.ownerName = "Невідомий";
        initializeLogger();
        log("Абстрактний об'єкт ClimbingGear створено (default constructor).");
    }

    /**
     * Параметризований конструктор.
     *
     * @param rope      Альпіністська мотузка.
     * @param harness   Альпіністська обв'язка.
     * @param helmet    Альпіністська каска.
     * @param ownerName Ім'я власника спорядження.
     */
    public ClimbingGear(Rope rope, Harness harness, Helmet helmet, String ownerName) {
        this.rope = rope;
        this.harness = harness;
        this.helmet = helmet;
        this.ownerName = ownerName;
        initializeLogger();
        log("Абстрактний об'єкт ClimbingGear створено з параметрами для: " + ownerName);
    }

    /**
     * Ініціалізує PrintWriter для запису логів у файл "log.txt".
     */
    private void initializeLogger() {
        try {
            this.logWriter = new PrintWriter("log.txt");
        } catch (FileNotFoundException e) {
            System.err.println("Помилка: не вдалося відкрити файл логування. " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Записує повідомлення у файл логування з часовою міткою.
     * (Змінено на protected для доступу в підкласах)
     *
     * @param message Повідомлення для запису.
     */
    protected void log(String message) {
        if (logWriter != null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            logWriter.println("[" + timestamp + "] " + message);
        }
    }

    // --- Абстрактний метод ---
    // Класи-нащадки ОБОВ'ЯЗКОВО повинні реалізувати цей метод.

    /**
     * Виконує перевірку безпеки всього спорядження.
     * Конкретна реалізація залежить від типу спорядження.
     */
    public abstract void performSafetyCheck();


    // --- Існуючі методи з Лаб. 2 ---

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
        log("Ім'я власника змінено на: " + ownerName);
    }

    public String getOwnerName() {
        log("Отримано доступ до імені власника: " + this.ownerName);
        return this.ownerName;
    }

    public void putOnHarness() {
        System.out.println(ownerName + " надягає обв'язку.");
        log("Дія: putOnHarness.");
    }

    public void putOnHelmet() {
        System.out.println(ownerName + " надягає каску.");
        log("Дія: putOnHelmet.");
    }

    public void tieRope() {
        System.out.println("Прив'язування " + rope.getLength() + "м мотузки до обв'язки.");
        log("Дія: tieRope.");
    }

    public void coilRope() {
        System.out.println("Змотування мотузки для зберігання.");
        log("Дія: coilRope.");
    }

    public void adjustHelmet() {
        System.out.println("Налаштування " + helmet.getColor().toLowerCase() + " каски для щільного прилягання.");
        log("Дія: adjustHelmet.");
    }

    public void cleanGear() {
        System.out.println("Чищення всього спорядження: мотузки, обв'язки та каски.");
        log("Дія: cleanGear.");
    }

    /**
     * Відображає поточну інформацію про базове спорядження.
     */
    public void displayGearDetails() {
        System.out.println("\n--- Базове спорядження для " + ownerName + " ---");
        System.out.println(rope.toString());
        System.out.println(harness.toString());
        System.out.println(helmet.toString());
        System.out.println("---------------------------------------\n");
        log("Дія: displayGearDetails (Base).");
    }

    /**
     * Закриває файл логування.
     */
    public void closeLog() {
        if (logWriter != null) {
            log("Закриття файлу логування.");
            System.out.println("Файл логування було закрито.");
            logWriter.close();
        }
    }
}
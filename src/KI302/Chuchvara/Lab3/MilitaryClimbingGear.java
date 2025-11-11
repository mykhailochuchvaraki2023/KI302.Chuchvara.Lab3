package KI302.Chuchvara.Lab3;

/**
 * Клас {@code MilitaryClimbingGear} представляє спорядження військового альпініста.
 * Він успадковує базове спорядження від {@link ClimbingGear} та додає
 * специфічні військові характеристики, такі як броня та ПНБ.
 * Також реалізує інтерфейс {@link Tactical} для тактичних дій.
 *
 * @author Чучвара M.M.
 * @version 1.0
 */
public class MilitaryClimbingGear extends ClimbingGear implements Tactical {

    private String armorRating;
    private boolean nightVisionEquipped;

    /**
     * Параметризований конструктор для військового спорядження.
     *
     * @param rope        Альпіністська мотузка.
     * @param harness     Альпіністська обв'язка.
     * @param helmet      Альпіністська каска (зазвичай балістична).
     * @param ownerName   Ім'я або позивний бійця.
     * @param armorRating Клас захисту спорядження.
     */
    public MilitaryClimbingGear(Rope rope, Harness harness, Helmet helmet, String ownerName, String armorRating) {
        // Виклик конструктора батьківського класу (ClimbingGear)
        super(rope, harness, helmet, ownerName);
        this.armorRating = armorRating;
        this.nightVisionEquipped = false; // ПНБ за замовчуванням не встановлено
        log("Створено об'єкт MilitaryClimbingGear для: " + ownerName + ", Клас броні: " + armorRating);
    }

    /**
     * Встановлює або знімає прилад нічного бачення.
     *
     * @param equip {@code true} для встановлення, {@code false} для зняття.
     */
    public void equipNightVision(boolean equip) {
        this.nightVisionEquipped = equip;
        String status = equip ? "встановлено" : "знято";
        System.out.println("Прилад нічного бачення " + status + " на каску.");
        log("Дія: equipNightVision - " + status);
    }

    // --- Реалізація абстрактного методу ---

    /**
     * {@inheritDoc}
     * Виконує специфічну військову перевірку безпеки,
     * включаючи перевірку броні та ПНБ.
     */
    @Override
    public void performSafetyCheck() {
        log("Дія: performSafetyCheck (Military)");
        System.out.println("--- Військова перевірка безпеки для " + ownerName + " ---");
        System.out.println("Перевірка каски: " + helmet.getColor() + ", " + helmet.getMaterial() + ". OK.");
        System.out.println("Перевірка обв'язки: Розмір " + harness.getSize() + ". Пряжки надійно застібнуті. OK.");
        System.out.println("Перевірка мотузки: " + rope.getType() + ", " + rope.getLength() + "м. Цілісність підтверджено. OK.");
        System.out.println("Перевірка броні: " + armorRating + ". Пластини на місці. OK.");
        System.out.println("Статус ПНБ: " + (nightVisionEquipped ? "Встановлено та перевірено" : "Відсутній"));
        System.out.println("-------------------------------------------------");
    }

    // --- Реалізація методів інтерфейсу Tactical ---

    /**
     * {@inheritDoc}
     */
    @Override
    public void applyCamouflage(String pattern) {
        System.out.println(ownerName + " наносить " + pattern + " камуфляж на каску та спорядження.");
        log("Дія: applyCamouflage - " + pattern);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void conductStealthOperation() {
        System.out.println(ownerName + " переходить у режим тихого пересування.");
        log("Дія: conductStealthOperation");
    }

    // --- Перевизначення (Override) методу ---

    /**
     * {@inheritDoc}
     * Відображає повну інформацію про спорядження, включаючи
     * базові та військові характеристики.
     */
    @Override
    public void displayGearDetails() {
        // Викликаємо метод батьківського класу, щоб надрукувати базову інформацію
        super.displayGearDetails();

        // Додаємо власну інформацію
        System.out.println("--- Військові характеристики ---");
        System.out.println("Клас броні: " + armorRating);
        System.out.println("ПНБ встановлено: " + (nightVisionEquipped ? "Так" : "Ні"));
        System.out.println("--------------------------------\n");
        log("Дія: displayGearDetails (Military)");
    }
}
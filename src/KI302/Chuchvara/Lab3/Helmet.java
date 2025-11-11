package KI302.Chuchvara.Lab3;

/**
 * Клас, що представляє альпіністську каску.
 * Зберігає інформацію про колір, матеріал та наявність вентиляції.
 *
 * @author Чучвара M.M.
 * @version 1.0
 */
public class Helmet {
    private String color;
    private String material;
    private boolean hasVentilation;

    /**
     * Конструктор за замовчуванням.
     */
    public Helmet() {
        this.color = "Білий";
        this.material = "Полікарбонат";
        this.hasVentilation = true;
    }

    /**
     * Параметризований конструктор.
     *
     * @param color          Колір каски.
     * @param material       Основний матеріал каски.
     * @param hasVentilation Чи є у каски вентиляція.
     */
    public Helmet(String color, String material, boolean hasVentilation) {
        this.color = color;
        this.material = material;
        this.hasVentilation = hasVentilation;
    }

    @Override
    public String toString() {
        return "Каска -> Колір: " + color + ", Матеріал: " + material + ", Вентиляція: " + (hasVentilation ? "Так" : "Ні");
    }

    // Getters
    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }
    // ... (інші getters/setters за потреби)
}
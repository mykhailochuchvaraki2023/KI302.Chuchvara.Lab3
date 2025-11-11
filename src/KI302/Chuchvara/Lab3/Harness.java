package KI302.Chuchvara.Lab3;

/**
 * Клас, що представляє альпіністську обв'язку (систему).
 * Містить дані про розмір, вагу та кількість петель для спорядження.
 *
 * @author Чучвара M.M.
 * @version 1.0
 */
public class Harness {
    private String size; // Розмір (S, M, L)
    private int weight; // Вага в грамах
    private int gearLoops; // Кількість петель для спорядження

    /**
     * Конструктор за замовчуванням.
     */
    public Harness() {
        this.size = "M";
        this.weight = 400;
        this.gearLoops = 4;
    }

    /**
     * Параметризований конструктор.
     *
     * @param size      Розмір обв'язки.
     * @param weight    Вага обв'язки в грамах.
     * @param gearLoops Кількість петель для спорядження.
     */
    public Harness(String size, int weight, int gearLoops) {
        this.size = size;
        this.weight = weight;
        this.gearLoops = gearLoops;
    }

    @Override
    public String toString() {
        return "Обв'язка -> Розмір: " + size + ", Вага: " + weight + "г, Петлі: " + gearLoops;
    }

    // Getters
    public String getSize() {
        return size;
    }
    // ... (інші getters/setters за потреби)
}
package KI302.Chuchvara.Lab3;

/**
 * Інтерфейс {@code Tactical} визначає поведінку для тактичного спорядження.
 * Класи, що реалізують цей інтерфейс, повинні надавати
 * функціонал для маскування та проведення стелс-операцій.
 *
 * @author Чучвара M.M.
 * @version 1.0
 */
public interface Tactical {

    /**
     * Застосовує камуфляж до спорядження.
     *
     * @param pattern Тип камуфляжу (наприклад, "лісовий", "цифровий").
     */
    void applyCamouflage(String pattern);

    /**
     * Виконує дію, пов'язану зі стелс-режимом.
     */
    void conductStealthOperation();
}
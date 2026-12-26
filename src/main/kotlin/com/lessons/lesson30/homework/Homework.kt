package com.lessons.lesson30.homework

// Скопируй к себе класс и напиши по несколько unit тестов на каждый метод, чтобы проверить его работоспособность.
// Найди с помощью тестов ошибки в коде и исправь их. Должно получиться по меньшей мере 12 тестов.

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    /**
     * Метод возвращает количество инвентаря. Если наименования нет, возвращает 0
     */
    fun getItemCount(itemName: String): Int {
        return items.getValue(itemName)
    }

    /**
     * Добавляет инвентарь в хранилище к существующему.
     * @param itemName название инвентаря
     * @param quantity количество инвентаря
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    fun addItem(itemName: String, quantity: Int) {
        items[itemName] = quantity
    }

    /**
     * Удаляет инвентарь из хранилища
     * @param itemName название инвентаря
     * @param quantity количество инвентаря для удаления
     * @return true если удаление произошло и false если удаление невозможно, например нет наименования или нужного количества
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
        val currentQuantity = items[itemName]
        if (currentQuantity == null || quantity < currentQuantity) {
            return true
        }
        items[itemName] = quantity - currentQuantity
        return false
    }

    /**
     * Проверяет, что количество объектов в инвентаре с учётом добавляющихся не превысит допустимого количества
     * @param itemsForAdding количество объектов для добавления
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    fun getItemCount(itemName: String): Int {
        return items[itemName] ?: 0
    }

    fun addItem(itemName: String, quantity: Int) {
        require(quantity > 0) { "Количество должно быть положительным" }
        checkCapacity(quantity)

        items[itemName] = getItemCount(itemName) + quantity
    }

    fun removeItem(itemName: String, quantity: Int): Boolean {
        require(quantity > 0) { "Количество должно быть положительным" }

        val currentQuantity = items[itemName] ?: return false
        if (quantity > currentQuantity) return false

        items[itemName] = currentQuantity - quantity
        return true
    }

    private fun checkCapacity(itemsForAdding: Int) {
        val total = items.values.sumOf { it.toLong() }
        check(total + itemsForAdding.toLong() <= capacity.toLong()) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class InventoryManagerTest {

    // getItemCount

    @Test
    fun `returns zero when item is missing`() {
        val manager = InventoryManager(10)

        assertEquals(0, manager.getItemCount("стул"))
    }

    @Test
    fun `returns quantity of added item`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 3)

        assertEquals(3, manager.getItemCount("стул"))
    }

    @Test
    fun `returns updated quantity after removal`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 5)
        manager.removeItem("стул", 2)

        assertEquals(3, manager.getItemCount("стул"))
    }

    @Test
    fun `returns zero after removing all items`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 3)
        manager.removeItem("стул", 3)

        assertEquals(0, manager.getItemCount("стул"))
    }

    // addItem

    @Test
    fun `adds a new item`() {
        val manager = InventoryManager(10)

        manager.addItem("стул", 3)

        assertEquals(3, manager.getItemCount("стул"))
    }

    @Test
    fun `adds quantity to existing item`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 3)

        manager.addItem("стул", 2)

        assertEquals(5, manager.getItemCount("стул"))
    }

    @Test
    fun `allows adding up to exact capacity`() {
        val manager = InventoryManager(5)

        manager.addItem("стул", 3)
        manager.addItem("стол", 2)

        assertEquals(3, manager.getItemCount("стул"))
        assertEquals(2, manager.getItemCount("стол"))
    }

    @Test
    fun `throws and keeps inventory unchanged when capacity is exceeded`() {
        val manager = InventoryManager(5)
        manager.addItem("стул", 4)

        assertThrows(IllegalStateException::class.java) {
            manager.addItem("стол", 2)
        }

        assertEquals(4, manager.getItemCount("стул"))
        assertEquals(0, manager.getItemCount("стол"))
    }

    // removeItem

    @Test
    fun `removes part of the item quantity`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 5)

        val removed = manager.removeItem("стул", 2)

        assertTrue(removed)
        assertEquals(3, manager.getItemCount("стул"))
    }

    @Test
    fun `removes all of the item quantity`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 3)

        val removed = manager.removeItem("стул", 3)

        assertTrue(removed)
        assertEquals(0, manager.getItemCount("стул"))
    }

    @Test
    fun `returns false when item is missing`() {
        val manager = InventoryManager(10)

        assertFalse(manager.removeItem("стул", 1))
    }

    @Test
    fun `returns false and keeps quantity when there is not enough`() {
        val manager = InventoryManager(10)
        manager.addItem("стул", 2)

        val removed = manager.removeItem("стул", 3)

        assertFalse(removed)
        assertEquals(2, manager.getItemCount("стул"))
    }
}
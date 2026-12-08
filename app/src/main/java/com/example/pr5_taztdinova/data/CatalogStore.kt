package com.example.pr5_taztdinova.data

object CatalogStore {
    private val items: List<MarketItem> = listOf(
        MarketItem(
            itemId = 101,
            name = "Кофеварка рожковая Barista Home",
            brand = "DelonghiLine",
            section = "Техника для кухни",
            costRub = 11490,
            discountPercent = 15,
            warehouse = "Склад Екатеринбург",
            inStockCount = 9,
            warrantyMonths = 24,
            details = "Компактная рожковая кофеварка с давлением 15 бар, ручным капучинатором и съемным резервуаром для воды на 1.2 литра.",
            hotlineNumber = "+78003332211"
        ),
        MarketItem(
            itemId = 102,
            name = "Фитнес-браслет PulseBand 4",
            brand = "SportTrack",
            section = "Гаджеты",
            costRub = 2790,
            discountPercent = 10,
            warehouse = "Склад Казань",
            inStockCount = 24,
            warrantyMonths = 12,
            details = "Браслет с AMOLED-экраном, подсчетом шагов, контролем пульса и сна, защитой от воды и автономной работой до 14 дней.",
            hotlineNumber = "+78003332212"
        ),
        MarketItem(
            itemId = 103,
            name = "Набор посуды Nordic 6 предметов",
            brand = "HomeChef",
            section = "Кухня",
            costRub = 5490,
            discountPercent = 20,
            warehouse = "Склад Екатеринбург",
            inStockCount = 6,
            warrantyMonths = 18,
            details = "Кастрюли с толстым индукционным дном из нержавеющей стали и стеклянными крышками с пароотводом.",
            hotlineNumber = "+78003332213"
        ),
        MarketItem(
            itemId = 104,
            name = "Коврик для йоги EcoMat 6 мм",
            brand = "FitBalance",
            section = "Спорт и отдых",
            costRub = 1890,
            discountPercent = 0,
            warehouse = "Склад Москва",
            inStockCount = 31,
            warrantyMonths = 6,
            details = "Нескользящий коврик из износостойкого материала TPE с ремнем для переноски, подходит для домашних тренировок.",
            hotlineNumber = "+78003332214"
        ),
        MarketItem(
            itemId = 105,
            name = "Увлажнитель воздуха AquaMist",
            brand = "AirCare",
            section = "Климат",
            costRub = 3990,
            discountPercent = 12,
            warehouse = "Склад Екатеринбург",
            inStockCount = 14,
            warrantyMonths = 12,
            details = "Ультразвуковой увлажнитель с верхним заливом воды, ночным режимом и автоматическим отключением при пустом баке.",
            hotlineNumber = "+78003332215"
        ),
        MarketItem(
            itemId = 106,
            name = "Портативная колонка SoundBox Mini",
            brand = "AcousticPro",
            section = "Аудио",
            costRub = 3250,
            discountPercent = 5,
            warehouse = "Склад Новосибирск",
            inStockCount = 18,
            warrantyMonths = 12,
            details = "Беспроводная колонка мощностью 15 Вт с разъемом USB-C, влагозащищенным корпусом и временем работы до 10 часов.",
            hotlineNumber = "+78003332216"
        ),
        MarketItem(
            itemId = 107,
            name = "Плед вязаный WarmTouch 150x200",
            brand = "CozyHome",
            section = "Текстиль",
            costRub = 2390,
            discountPercent = 0,
            warehouse = "Склад Казань",
            inStockCount = 11,
            warrantyMonths = 6,
            details = "Мягкий плед крупной вязки из смесовой пряжи с хлопком, сохраняет форму после стирки и не электризуется.",
            hotlineNumber = "+78003332217"
        )
    )

    fun allItems(): List<MarketItem> {
        return items
    }

    fun findById(targetId: Int): MarketItem? {
        return items.firstOrNull { it.itemId == targetId }
    }
}

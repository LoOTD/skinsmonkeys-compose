package com.example.skinsmonkeys_compose

import com.example.skinsmokeys_cmpose.R

data class Product(
    val id: Int,
    val name: String,
    val price: String,
    val description: String,
    val imageRes: Int,
    val category: ProductCategory
)

enum class ProductCategory {
    SKINS,
    GLOVES,
    KNIVES
}

object ProductRepository {
    fun getSkins(): List<Product> {
        val baseProducts = listOf(
            Product(1, "AWP | Fade", "$2,500", "Легендарная AWP с градиентом Fade. Один из самых популярных скинов в CS:2.", R.drawable.fade_awp, ProductCategory.SKINS),
            Product(2, "AWP | Dragon Lore", "$8,000", "Редчайший скин AWP с драконом. Мечта любого коллекционера.", R.drawable.lore, ProductCategory.SKINS),
            Product(3, "AWP | Neo-Noir", "$150", "Стильный дизайн в неоновых тонах. Отличный выбор для игры.", R.drawable.awp_girl, ProductCategory.SKINS),
            Product(4, "AWP | Chromatic Aberration", "$300", "Яркий зеленый дизайн с абберацией.", R.drawable.awp_green, ProductCategory.SKINS)
        )

        return baseProducts + baseProducts.mapIndexed { index, product ->
            product.copy(id = product.id + 4 + index * 4)
        } + baseProducts.mapIndexed { index, product ->
            product.copy(id = product.id + 8 + index * 4)
        }
    }

    fun getGloves(): List<Product> {
        val baseProducts = listOf(
            Product(101, "Specialist Gloves | Fade", "$1,200", "Перчатки специалиста с градиентом Fade.", R.drawable.gloves_1, ProductCategory.GLOVES),
            Product(102, "Sport Gloves | Vice", "$800", "Спортивные перчатки в ярком дизайне.", R.drawable.gloves_2, ProductCategory.GLOVES),
            Product(103, "Driver Gloves | Crimson Weave", "$1,500", "Водительские перчатки с красным плетением.", R.drawable.gloves_3, ProductCategory.GLOVES),
            Product(104, "Hand Wraps | Badlands", "$600", "Бинты для рук с пустынным камуфляжем.", R.drawable.gloves_4, ProductCategory.GLOVES)
        )

        val secondBatch = listOf(
            Product(105, "Specialist Gloves | Fade", "$1,200", "Перчатки специалиста с градиентом Fade.", R.drawable.gloves_5, ProductCategory.GLOVES),
            Product(106, "Sport Gloves | Vice", "$800", "Спортивные перчатки в ярком дизайне.", R.drawable.gloves_6, ProductCategory.GLOVES),
            Product(107, "Driver Gloves | Crimson Weave", "$1,500", "Водительские перчатки с красным плетением.", R.drawable.gloves_7, ProductCategory.GLOVES),
            Product(108, "Hand Wraps | Badlands", "$600", "Бинты для рук с пустынным камуфляжем.", R.drawable.gloves_8, ProductCategory.GLOVES)
        )

        val thirdBatch = baseProducts.mapIndexed { index, product ->
            product.copy(id = product.id + 8)
        }

        return baseProducts + secondBatch + thirdBatch
    }

    fun getKnives(): List<Product> {
        val baseProducts = listOf(
            Product(201, "★ Karambit | Fade", "$3,500", "Легендарный нож Karambit с градиентом Fade.", R.drawable.knife1, ProductCategory.KNIVES),
            Product(202, "★ Butterfly Knife | Doppler", "$2,800", "Нож-бабочка с эффектом Doppler.", R.drawable.knife2, ProductCategory.KNIVES),
            Product(203, "★ M9 Bayonet | Tiger Tooth", "$1,900", "M9 штык-нож с тигровым узором.", R.drawable.knife3, ProductCategory.KNIVES),
            Product(204, "★ Gut Knife | Autotronic", "$400", "Компактный нож с техно-дизайном.", R.drawable.knife4, ProductCategory.KNIVES)
        )

        val secondBatch = listOf(
            Product(205, "★ Karambit | Fade", "$3,500", "Легендарный нож Karambit с градиентом Fade.", R.drawable.knife5, ProductCategory.KNIVES),
            Product(206, "★ Butterfly Knife | Doppler", "$2,800", "Нож-бабочка с эффектом Doppler.", R.drawable.knife6, ProductCategory.KNIVES),
            Product(207, "★ M9 Bayonet | Tiger Tooth", "$1,900", "M9 штык-нож с тигровым узором.", R.drawable.knife1, ProductCategory.KNIVES),
            Product(208, "★ Gut Knife | Autotronic", "$400", "Компактный нож с техно-дизайном.", R.drawable.knife2, ProductCategory.KNIVES)
        )

        val thirdBatch = baseProducts.mapIndexed { index, product ->
            product.copy(id = product.id + 8)
        }

        return baseProducts + secondBatch + thirdBatch
    }
}
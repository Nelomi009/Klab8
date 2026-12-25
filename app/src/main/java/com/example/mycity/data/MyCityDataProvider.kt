package com.example.mycity.data

import com.example.mycity.R
import com.example.mycity.model.Category
import com.example.mycity.model.Place

object MyCityDataProvider {
    val allPlaces = listOf(
        Place(1, "Парк Чудес", "Центральный парк развлечений с аттракционами и колесом обозрения на набережной Томи.", R.drawable.park_chudes, Category.PARK),
        Place(2, "Парк Ангелов", "Современный мемориальный парк с музыкальной башней, водопадом и зонами отдыха.", R.drawable.park_angelov, Category.PARK),
        Place(3, "Комсомольский парк имени Веры Волошиной", "Отличное место для прогулок, есть спортивные площадки и кинотеатр рядом.", R.drawable.park_komsomolskiy, Category.PARK),

        Place(4, "Забой", "Культовый ресторан шахтерской тематики с сибирской кухней и аутентичным интерьером.", R.drawable.rest_zaboy, Category.RESTAURANT),
        Place(5, "Port42", "Ресторан на набережной с панорамным видом на реку и авторской кухней.", R.drawable.rest_port42, Category.RESTAURANT),
        Place(6, "Hofbrau Kemerovo", "Традиционный баварский ресторан-пивоварня с сытными мясными блюдами.", R.drawable.rest_hofbrau, Category.RESTAURANT),

        Place(7, "Coffee Like", "Популярная сеть формата 'кофе с собой' с отличным выбором сезонных напитков.", R.drawable.coffee_like, Category.COFFEE_SHOP),
        Place(8, "Подорожник", "Легендарная местная сеть быстрого питания и горячего кофе.", R.drawable.coffee_podorozhnik, Category.COFFEE_SHOP),
        Place(9, "Академия Кофе", "Уютная кофейня с альтернативными способами заваривания и свежей выпечкой.", R.drawable.coffee_akademiya, Category.COFFEE_SHOP),

        Place(10, "Юбилейный", "Современный кинотеатр в ТРК 'Променад-3' с комфортными залами.", R.drawable.cinema_yubileyniy, Category.CINEMA),
        Place(11, "Космос", "Один из старейших кинотеатров города с обновленными залами и IMAX.", R.drawable.cinema_kosmos, Category.CINEMA),
        Place(12, "Rio Cinema", "Кинотеатр в ТРЦ 'РИО' с удобными креслами и отличным звуком.", R.drawable.cinema_rio, Category.CINEMA),

        Place(13, "Лапландия", "Один из крупнейших торгово-развлекательных центров города.", R.drawable.mall_laplandiya, Category.MALL),
        Place(14, "Летосити", "Современный ТЦ с уникальным фуд-кортом и панорамными окнами.", R.drawable.mall_letocity, Category.MALL),
        Place(15, "Гринвич", "Компактный торговый центр в молодежном районе ФПК.", R.drawable.mall_grinvich, Category.MALL)
    )
}
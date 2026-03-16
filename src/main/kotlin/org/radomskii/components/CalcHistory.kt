package org.radomskii.components

import jakarta.enterprise.context.ApplicationScoped
import org.radomskii.dto.HistoryItem

@ApplicationScoped
class CalcHistory {
    val items = ArrayDeque<HistoryItem>(10)
    fun add(item: HistoryItem) {
        if (items.size >= 10) items.removeFirst()
        items.addLast(item)
    }
}
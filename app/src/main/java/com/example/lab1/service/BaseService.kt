package com.example.lab1.service

import com.example.lab1.interfaces.BaseDao


abstract class BaseService<T>(
    private val dao: BaseDao<T>,
    private val getId: (T) -> Long
) {
    suspend fun insert(item: T): Long = dao.insert(item)

    suspend fun update(item: T): Int = dao.update(item)

    suspend fun delete(item: T): Int = dao.delete(item)

    suspend fun save(item: T) {
        if (getId(item) == 0L) insert(item) else update(item)
    }
}

package com.example.data.local.dataBase

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.data.local.dao.OutBoxDao
import com.example.data.local.dao.WorkSpaceDao
import com.example.data.local.entity.OutBoxEntity
import com.example.data.local.entity.WorkSpaceEntity


@Database(
    entities = [WorkSpaceEntity::class, OutBoxEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SyncManagerDatabase: RoomDatabase() {
    abstract val workSpaceDao: WorkSpaceDao
    abstract val outBoxDao: OutBoxDao
}


package com.grameenlight.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.grameenlight.data.local.dao.ComplaintDao;
import com.grameenlight.data.local.dao.PoleDao;
import com.grameenlight.data.local.entity.ComplaintEntity;
import com.grameenlight.data.local.entity.PoleEntity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2 = {"Lcom/grameenlight/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "complaintDao", "Lcom/grameenlight/data/local/dao/ComplaintDao;", "poleDao", "Lcom/grameenlight/data/local/dao/PoleDao;", "app_debug"})
@androidx.room.Database(entities = {com.grameenlight.data.local.entity.PoleEntity.class, com.grameenlight.data.local.entity.ComplaintEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.data.local.dao.PoleDao poleDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.grameenlight.data.local.dao.ComplaintDao complaintDao();
}
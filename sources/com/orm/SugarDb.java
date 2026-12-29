package com.orm;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.orm.util.ManifestHelper;
import com.orm.util.SugarCursorFactory;

/* JADX INFO: loaded from: classes.dex */
public class SugarDb extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SchemaGenerator f11287f;
    private SQLiteDatabase g;
    private int h;

    public SugarDb(Context context) {
        super(context, ManifestHelper.a(context), new SugarCursorFactory(ManifestHelper.c(context)), ManifestHelper.b(context));
        this.h = 0;
        this.f11287f = new SchemaGenerator(context);
    }

    public synchronized SQLiteDatabase a() {
        if (this.g == null) {
            this.g = getWritableDatabase();
        }
        return this.g;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        Log.d("SUGAR", "getReadableDatabase");
        int i = this.h - 1;
        this.h = i;
        if (i == 0) {
            Log.d("SUGAR", "closing");
            super.close();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getReadableDatabase() {
        Log.d("SUGAR", "getReadableDatabase");
        this.h++;
        return super.getReadableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f11287f.b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f11287f.e(sQLiteDatabase, i, i2);
    }
}

package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SchemaManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f0 implements h0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f2386a = new f0();

    private f0() {
    }

    public static h0.a b() {
        return f2386a;
    }

    @Override // b.d.a.a.i.x.j.h0.a
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }
}

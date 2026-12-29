package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class q implements b0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f2405a;

    private q(SQLiteDatabase sQLiteDatabase) {
        this.f2405a = sQLiteDatabase;
    }

    public static b0.d b(SQLiteDatabase sQLiteDatabase) {
        return new q(sQLiteDatabase);
    }

    @Override // b.d.a.a.i.x.j.b0.d
    public Object a() {
        return b0.o(this.f2405a);
    }
}

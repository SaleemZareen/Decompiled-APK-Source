package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class y implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2415a;

    private y(String str) {
        this.f2415a = str;
    }

    public static b0.b a(String str) {
        return new y(str);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.N(this.f2415a, (SQLiteDatabase) obj);
    }
}

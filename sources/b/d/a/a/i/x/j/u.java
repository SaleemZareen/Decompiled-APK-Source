package b.d.a.a.i.x.j;

import android.database.Cursor;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class u implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f2409a = new u();

    private u() {
    }

    public static b0.b a() {
        return f2409a;
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).moveToNext());
    }
}

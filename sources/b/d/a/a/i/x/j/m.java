package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class m implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2399a;

    private m(long j) {
        this.f2399a = j;
    }

    public static b0.b a(long j) {
        return new m(j);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return Integer.valueOf(((SQLiteDatabase) obj).delete("events", "timestamp_ms < ?", new String[]{String.valueOf(this.f2399a)}));
    }
}

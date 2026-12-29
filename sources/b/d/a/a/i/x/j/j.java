package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class j implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f2395b;

    private j(long j, b.d.a.a.i.m mVar) {
        this.f2394a = j;
        this.f2395b = mVar;
    }

    public static b0.b a(long j, b.d.a.a.i.m mVar) {
        return new j(j, mVar);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.P(this.f2394a, this.f2395b, (SQLiteDatabase) obj);
    }
}

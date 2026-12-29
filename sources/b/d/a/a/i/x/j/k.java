package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class k implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f2397b;

    private k(b0 b0Var, b.d.a.a.i.m mVar) {
        this.f2396a = b0Var;
        this.f2397b = mVar;
    }

    public static b0.b a(b0 b0Var, b.d.a.a.i.m mVar) {
        return new k(b0Var, mVar);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.E(this.f2396a, this.f2397b, (SQLiteDatabase) obj);
    }
}

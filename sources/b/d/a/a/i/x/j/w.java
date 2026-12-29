package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class w implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f2411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f2412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.h f2413c;

    private w(b0 b0Var, b.d.a.a.i.m mVar, b.d.a.a.i.h hVar) {
        this.f2411a = b0Var;
        this.f2412b = mVar;
        this.f2413c = hVar;
    }

    public static b0.b a(b0 b0Var, b.d.a.a.i.m mVar, b.d.a.a.i.h hVar) {
        return new w(b0Var, mVar, hVar);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.K(this.f2411a, this.f2412b, this.f2413c, (SQLiteDatabase) obj);
    }
}

package b.d.a.a.i.x.j;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a0 implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f2370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f2371b;

    private a0(b0 b0Var, b.d.a.a.i.m mVar) {
        this.f2370a = b0Var;
        this.f2371b = mVar;
    }

    public static b0.b a(b0 b0Var, b.d.a.a.i.m mVar) {
        return new a0(b0Var, mVar);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.x(this.f2370a, this.f2371b, (SQLiteDatabase) obj);
    }
}

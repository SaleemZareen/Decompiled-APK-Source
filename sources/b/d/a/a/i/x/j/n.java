package b.d.a.a.i.x.j;

import android.database.Cursor;
import java.util.List;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class n implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f2400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f2401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.m f2402c;

    private n(b0 b0Var, List list, b.d.a.a.i.m mVar) {
        this.f2400a = b0Var;
        this.f2401b = list;
        this.f2402c = mVar;
    }

    public static b0.b a(b0 b0Var, List list, b.d.a.a.i.m mVar) {
        return new n(b0Var, list, mVar);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.F(this.f2400a, this.f2401b, this.f2402c, (Cursor) obj);
    }
}

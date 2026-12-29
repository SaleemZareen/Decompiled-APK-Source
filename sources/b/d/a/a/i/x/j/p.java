package b.d.a.a.i.x.j;

import android.database.Cursor;
import java.util.Map;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class p implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2404a;

    private p(Map map) {
        this.f2404a = map;
    }

    public static b0.b a(Map map) {
        return new p(map);
    }

    @Override // b.d.a.a.i.x.j.b0.b
    public Object apply(Object obj) {
        return b0.I(this.f2404a, (Cursor) obj);
    }
}

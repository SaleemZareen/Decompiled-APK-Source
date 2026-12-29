package b.d.a.a.i.y;

/* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b.d.a.a.i.u.a.b<b.d.a.a.i.y.a> {

    /* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f2418a = new d();
    }

    public static d a() {
        return a.f2418a;
    }

    public static b.d.a.a.i.y.a c() {
        b.d.a.a.i.y.a aVarB = b.b();
        b.d.a.a.i.u.a.d.c(aVarB, "Cannot return null from a non-@Nullable @Provides method");
        return aVarB;
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b.d.a.a.i.y.a get() {
        return c();
    }
}

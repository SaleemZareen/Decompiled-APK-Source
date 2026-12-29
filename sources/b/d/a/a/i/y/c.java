package b.d.a.a.i.y;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b.d.a.a.i.u.a.b<b.d.a.a.i.y.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f2417a = new c();
    }

    public static c a() {
        return a.f2417a;
    }

    public static b.d.a.a.i.y.a b() {
        b.d.a.a.i.y.a aVarA = b.a();
        b.d.a.a.i.u.a.d.c(aVarA, "Cannot return null from a non-@Nullable @Provides method");
        return aVarA;
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b.d.a.a.i.y.a get() {
        return b();
    }
}

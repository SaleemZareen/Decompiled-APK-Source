package b.d.a.a.i.x.j;

/* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements b.d.a.a.i.u.a.b<d> {

    /* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f2389a = new h();
    }

    public static h a() {
        return a.f2389a;
    }

    public static d c() {
        d dVarC = e.c();
        b.d.a.a.i.u.a.d.c(dVarC, "Cannot return null from a non-@Nullable @Provides method");
        return dVarC;
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c();
    }
}

package b.d.a.a.i.x.j;

/* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements b.d.a.a.i.u.a.b<String> {

    /* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f2385a = new f();
    }

    public static f a() {
        return a.f2385a;
    }

    public static String b() {
        String strA = e.a();
        b.d.a.a.i.u.a.d.c(strA, "Cannot return null from a non-@Nullable @Provides method");
        return strA;
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}

package b.d.a.c.c;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f2442b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2443a = new b();

    static {
        c cVar = new c();
        synchronized (c.class) {
            f2442b = cVar;
        }
    }

    private c() {
    }

    public static b a() {
        return b().f2443a;
    }

    private static c b() {
        c cVar;
        synchronized (c.class) {
            cVar = f2442b;
        }
        return cVar;
    }
}

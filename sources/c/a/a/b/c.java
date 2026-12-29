package c.a.a.b;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: Flowable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f2865a = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    public static int b() {
        return f2865a;
    }

    public final c<T> c() {
        return d(b(), false, true);
    }

    public final c<T> d(int i, boolean z, boolean z2) {
        c.a.a.e.b.b.a(i, "capacity");
        return c.a.a.f.a.k(new c.a.a.e.e.a.c(this, i, z2, z, c.a.a.e.b.a.f2873b));
    }

    public final c<T> e() {
        return c.a.a.f.a.k(new c.a.a.e.e.a.d(this));
    }

    public final c<T> f() {
        return c.a.a.f.a.k(new c.a.a.e.e.a.f(this));
    }
}

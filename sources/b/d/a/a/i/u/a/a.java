package b.d.a.a.i.u.a;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements d.a.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2336c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile d.a.a<T> f2337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f2338b = f2336c;

    private a(d.a.a<T> aVar) {
        this.f2337a = aVar;
    }

    public static <P extends d.a.a<T>, T> d.a.a<T> a(P p) {
        d.b(p);
        return p instanceof a ? p : new a(p);
    }

    public static Object b(Object obj, Object obj2) {
        if (!(obj != f2336c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // d.a.a
    public T get() {
        T t = (T) this.f2338b;
        Object obj = f2336c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f2338b;
                if (t == obj) {
                    t = this.f2337a.get();
                    b(this.f2338b, t);
                    this.f2338b = t;
                    this.f2337a = null;
                }
            }
        }
        return t;
    }
}

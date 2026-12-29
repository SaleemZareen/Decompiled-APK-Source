package b.c.a.a.i;

import b.c.a.a.i.f.a;

/* JADX INFO: compiled from: ObjectPool.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T extends a> {
    private static int g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f2254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f2256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2257f;

    /* JADX INFO: compiled from: ObjectPool.java */
    public static abstract class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static int f2258b = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2259a = f2258b;

        protected abstract a a();
    }

    private f(int i, T t) {
        if (i <= 0) {
            throw new IllegalArgumentException("Object Pool must be instantiated with a capacity greater than 0!");
        }
        this.f2253b = i;
        this.f2254c = new Object[i];
        this.f2255d = 0;
        this.f2256e = t;
        this.f2257f = 1.0f;
        d();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] b.c.a.a.i.f.class) */
    public static synchronized f a(int i, a aVar) {
        f fVar;
        synchronized (f.class) {
            fVar = new f(i, aVar);
            int i2 = g;
            fVar.f2252a = i2;
            g = i2 + 1;
        }
        return fVar;
    }

    private void d() {
        e(this.f2257f);
    }

    private void e(float f2) {
        int i = this.f2253b;
        int i2 = (int) (i * f2);
        if (i2 < 1) {
            i = 1;
        } else if (i2 <= i) {
            i = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            this.f2254c[i3] = this.f2256e.a();
        }
        this.f2255d = i - 1;
    }

    private void f() {
        int i = this.f2253b;
        int i2 = i * 2;
        this.f2253b = i2;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = this.f2254c[i3];
        }
        this.f2254c = objArr;
    }

    public synchronized T b() {
        T t;
        if (this.f2255d == -1 && this.f2257f > 0.0f) {
            d();
        }
        Object[] objArr = this.f2254c;
        int i = this.f2255d;
        t = (T) objArr[i];
        t.f2259a = a.f2258b;
        this.f2255d = i - 1;
        return t;
    }

    public synchronized void c(T t) {
        int i = t.f2259a;
        if (i != a.f2258b) {
            if (i == this.f2252a) {
                throw new IllegalArgumentException("The object passed is already stored in this pool!");
            }
            throw new IllegalArgumentException("The object to recycle already belongs to poolId " + t.f2259a + ".  Object cannot belong to two different pool instances simultaneously!");
        }
        int i2 = this.f2255d + 1;
        this.f2255d = i2;
        if (i2 >= this.f2254c.length) {
            f();
        }
        t.f2259a = this.f2252a;
        this.f2254c[this.f2255d] = t;
    }

    public void g(float f2) {
        if (f2 > 1.0f) {
            f2 = 1.0f;
        } else if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.f2257f = f2;
    }
}

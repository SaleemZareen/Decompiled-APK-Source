package c.a.a.e.d;

import c.a.a.b.g;

/* JADX INFO: compiled from: DeferredScalarDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public class b<T> extends a<T> {
    private static final long serialVersionUID = -5502432239815349361L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final g<? super T> f2874f;
    protected T g;

    public b(g<? super T> gVar) {
        this.f2874f = gVar;
    }

    @Override // c.a.a.e.c.c
    public final void clear() {
        lazySet(32);
        this.g = null;
    }

    public final void e(T t) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        g<? super T> gVar = this.f2874f;
        if (i == 8) {
            this.g = t;
            lazySet(16);
            gVar.d(null);
        } else {
            lazySet(2);
            gVar.d(t);
        }
        if (get() != 4) {
            gVar.a();
        }
    }

    public final boolean f() {
        return get() == 4;
    }

    @Override // c.a.a.c.c
    public void g() {
        set(4);
        this.g = null;
    }

    @Override // c.a.a.e.c.c
    public final T i() {
        if (get() != 16) {
            return null;
        }
        T t = this.g;
        this.g = null;
        lazySet(32);
        return t;
    }

    @Override // c.a.a.e.c.c
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // c.a.a.e.c.b
    public final int k(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }
}

package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    static final Object j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1710a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.b.a.b.b<q<? super T>, LiveData<T>.b> f1711b = new a.b.a.b.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1712c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f1713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile Object f1714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1715f;
    private boolean g;
    private boolean h;
    private final Runnable i;

    class LifecycleBoundObserver extends LiveData<T>.b implements i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final k f1716e;

        LifecycleBoundObserver(k kVar, q<? super T> qVar) {
            super(qVar);
            this.f1716e = kVar;
        }

        @Override // androidx.lifecycle.i
        public void d(k kVar, g.a aVar) {
            if (this.f1716e.getLifecycle().b() == g.b.DESTROYED) {
                LiveData.this.k(this.f1719a);
            } else {
                h(k());
            }
        }

        @Override // androidx.lifecycle.LiveData.b
        void i() {
            this.f1716e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.b
        boolean j(k kVar) {
            return this.f1716e == kVar;
        }

        @Override // androidx.lifecycle.LiveData.b
        boolean k() {
            return this.f1716e.getLifecycle().b().a(g.b.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f1710a) {
                obj = LiveData.this.f1714e;
                LiveData.this.f1714e = LiveData.j;
            }
            LiveData.this.l(obj);
        }
    }

    private abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q<? super T> f1719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1721c = -1;

        b(q<? super T> qVar) {
            this.f1719a = qVar;
        }

        void h(boolean z) {
            if (z == this.f1720b) {
                return;
            }
            this.f1720b = z;
            LiveData liveData = LiveData.this;
            int i = liveData.f1712c;
            boolean z2 = i == 0;
            liveData.f1712c = i + (z ? 1 : -1);
            if (z2 && z) {
                liveData.h();
            }
            LiveData liveData2 = LiveData.this;
            if (liveData2.f1712c == 0 && !this.f1720b) {
                liveData2.i();
            }
            if (this.f1720b) {
                LiveData.this.d(this);
            }
        }

        void i() {
        }

        boolean j(k kVar) {
            return false;
        }

        abstract boolean k();
    }

    public LiveData() {
        Object obj = j;
        this.f1714e = obj;
        this.i = new a();
        this.f1713d = obj;
        this.f1715f = -1;
    }

    static void b(String str) {
        if (a.b.a.a.a.c().a()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(LiveData<T>.b bVar) {
        if (bVar.f1720b) {
            if (!bVar.k()) {
                bVar.h(false);
                return;
            }
            int i = bVar.f1721c;
            int i2 = this.f1715f;
            if (i >= i2) {
                return;
            }
            bVar.f1721c = i2;
            bVar.f1719a.onChanged((Object) this.f1713d);
        }
    }

    void d(LiveData<T>.b bVar) {
        if (this.g) {
            this.h = true;
            return;
        }
        this.g = true;
        do {
            this.h = false;
            if (bVar != null) {
                c(bVar);
                bVar = null;
            } else {
                a.b.a.b.b<q<? super T>, LiveData<T>.b>.d dVarE = this.f1711b.e();
                while (dVarE.hasNext()) {
                    c((b) dVarE.next().getValue());
                    if (this.h) {
                        break;
                    }
                }
            }
        } while (this.h);
        this.g = false;
    }

    public T e() {
        T t = (T) this.f1713d;
        if (t != j) {
            return t;
        }
        return null;
    }

    public boolean f() {
        return this.f1712c > 0;
    }

    public void g(k kVar, q<? super T> qVar) {
        b("observe");
        if (kVar.getLifecycle().b() == g.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(kVar, qVar);
        LiveData<T>.b bVarL = this.f1711b.l(qVar, lifecycleBoundObserver);
        if (bVarL != null && !bVarL.j(kVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVarL != null) {
            return;
        }
        kVar.getLifecycle().a(lifecycleBoundObserver);
    }

    protected void h() {
    }

    protected void i() {
    }

    protected void j(T t) {
        boolean z;
        synchronized (this.f1710a) {
            z = this.f1714e == j;
            this.f1714e = t;
        }
        if (z) {
            a.b.a.a.a.c().b(this.i);
        }
    }

    public void k(q<? super T> qVar) {
        b("removeObserver");
        LiveData<T>.b bVarN = this.f1711b.n(qVar);
        if (bVarN == null) {
            return;
        }
        bVarN.i();
        bVarN.h(false);
    }

    protected void l(T t) {
        b("setValue");
        this.f1715f++;
        this.f1713d = t;
        d(null);
    }
}

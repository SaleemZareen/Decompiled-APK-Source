package c.a.a.e.e.b;

import c.a.a.b.h;
import c.a.a.e.g.k;

/* JADX INFO: compiled from: ObservableObserveOn.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d<T> extends c.a.a.e.e.b.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final h f2877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f2878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f2879d;

    /* JADX INFO: compiled from: ObservableObserveOn.java */
    static final class a<T> extends c.a.a.e.d.a<T> implements c.a.a.b.g<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final c.a.a.b.g<? super T> f2880f;
        final h.b g;
        final boolean h;
        final int i;
        c.a.a.e.c.c<T> j;
        c.a.a.c.c k;
        Throwable l;
        volatile boolean m;
        volatile boolean n;
        int o;
        boolean p;

        a(c.a.a.b.g<? super T> gVar, h.b bVar, boolean z, int i) {
            this.f2880f = gVar;
            this.g = bVar;
            this.h = z;
            this.i = i;
        }

        @Override // c.a.a.b.g
        public void a() {
            if (this.m) {
                return;
            }
            this.m = true;
            l();
        }

        @Override // c.a.a.b.g
        public void b(c.a.a.c.c cVar) {
            if (c.a.a.e.a.a.k(this.k, cVar)) {
                this.k = cVar;
                if (cVar instanceof c.a.a.e.c.a) {
                    c.a.a.e.c.a aVar = (c.a.a.e.c.a) cVar;
                    int iK = aVar.k(7);
                    if (iK == 1) {
                        this.o = iK;
                        this.j = aVar;
                        this.m = true;
                        this.f2880f.b(this);
                        l();
                        return;
                    }
                    if (iK == 2) {
                        this.o = iK;
                        this.j = aVar;
                        this.f2880f.b(this);
                        return;
                    }
                }
                this.j = new c.a.a.e.f.a(this.i);
                this.f2880f.b(this);
            }
        }

        @Override // c.a.a.b.g
        public void c(Throwable th) {
            if (this.m) {
                c.a.a.f.a.o(th);
                return;
            }
            this.l = th;
            this.m = true;
            l();
        }

        @Override // c.a.a.e.c.c
        public void clear() {
            this.j.clear();
        }

        @Override // c.a.a.b.g
        public void d(T t) {
            if (this.m) {
                return;
            }
            if (this.o != 2) {
                this.j.h(t);
            }
            l();
        }

        boolean e(boolean z, boolean z2, c.a.a.b.g<? super T> gVar) {
            if (this.n) {
                this.j.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.l;
            if (this.h) {
                if (!z2) {
                    return false;
                }
                this.n = true;
                if (th != null) {
                    gVar.c(th);
                } else {
                    gVar.a();
                }
                this.g.g();
                return true;
            }
            if (th != null) {
                this.n = true;
                this.j.clear();
                gVar.c(th);
                this.g.g();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.n = true;
            gVar.a();
            this.g.g();
            return true;
        }

        void f() {
            int iAddAndGet = 1;
            while (!this.n) {
                boolean z = this.m;
                Throwable th = this.l;
                if (!this.h && z && th != null) {
                    this.n = true;
                    this.f2880f.c(this.l);
                    this.g.g();
                    return;
                }
                this.f2880f.d(null);
                if (z) {
                    this.n = true;
                    Throwable th2 = this.l;
                    if (th2 != null) {
                        this.f2880f.c(th2);
                    } else {
                        this.f2880f.a();
                    }
                    this.g.g();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // c.a.a.c.c
        public void g() {
            if (this.n) {
                return;
            }
            this.n = true;
            this.k.g();
            this.g.g();
            if (this.p || getAndIncrement() != 0) {
                return;
            }
            this.j.clear();
        }

        @Override // c.a.a.e.c.c
        public T i() throws Throwable {
            return this.j.i();
        }

        @Override // c.a.a.e.c.c
        public boolean isEmpty() {
            return this.j.isEmpty();
        }

        void j() {
            c.a.a.e.c.c<T> cVar = this.j;
            c.a.a.b.g<? super T> gVar = this.f2880f;
            int iAddAndGet = 1;
            while (!e(this.m, cVar.isEmpty(), gVar)) {
                while (true) {
                    boolean z = this.m;
                    try {
                        T tI = cVar.i();
                        boolean z2 = tI == null;
                        if (e(z, z2, gVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            gVar.d(tI);
                        }
                    } catch (Throwable th) {
                        io.reactivex.rxjava3.exceptions.a.b(th);
                        this.n = true;
                        this.k.g();
                        cVar.clear();
                        gVar.c(th);
                        this.g.g();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // c.a.a.e.c.b
        public int k(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.p = true;
            return 2;
        }

        void l() {
            if (getAndIncrement() == 0) {
                this.g.b(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.p) {
                f();
            } else {
                j();
            }
        }
    }

    public d(c.a.a.b.f<T> fVar, h hVar, boolean z, int i) {
        super(fVar);
        this.f2877b = hVar;
        this.f2878c = z;
        this.f2879d = i;
    }

    @Override // c.a.a.b.e
    protected void i(c.a.a.b.g<? super T> gVar) {
        h hVar = this.f2877b;
        if (hVar instanceof k) {
            this.f2875a.a(gVar);
        } else {
            this.f2875a.a(new a(gVar, hVar.a(), this.f2878c, this.f2879d));
        }
    }
}

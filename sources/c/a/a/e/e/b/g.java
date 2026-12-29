package c.a.a.e.e.b;

import c.a.a.b.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSubscribeOn.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g<T> extends c.a.a.e.e.b.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final h f2882b;

    /* JADX INFO: compiled from: ObservableSubscribeOn.java */
    static final class a<T> extends AtomicReference<c.a.a.c.c> implements c.a.a.b.g<T>, c.a.a.c.c {
        private static final long serialVersionUID = 8094547886072529208L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final c.a.a.b.g<? super T> f2883f;
        final AtomicReference<c.a.a.c.c> g = new AtomicReference<>();

        a(c.a.a.b.g<? super T> gVar) {
            this.f2883f = gVar;
        }

        @Override // c.a.a.b.g
        public void a() {
            this.f2883f.a();
        }

        @Override // c.a.a.b.g
        public void b(c.a.a.c.c cVar) {
            c.a.a.e.a.a.i(this.g, cVar);
        }

        @Override // c.a.a.b.g
        public void c(Throwable th) {
            this.f2883f.c(th);
        }

        @Override // c.a.a.b.g
        public void d(T t) {
            this.f2883f.d(t);
        }

        void e(c.a.a.c.c cVar) {
            c.a.a.e.a.a.i(this, cVar);
        }

        @Override // c.a.a.c.c
        public void g() {
            c.a.a.e.a.a.a(this.g);
            c.a.a.e.a.a.a(this);
        }
    }

    /* JADX INFO: compiled from: ObservableSubscribeOn.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a<T> f2884f;

        b(a<T> aVar) {
            this.f2884f = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f2875a.a(this.f2884f);
        }
    }

    public g(c.a.a.b.f<T> fVar, h hVar) {
        super(fVar);
        this.f2882b = hVar;
    }

    @Override // c.a.a.b.e
    public void i(c.a.a.b.g<? super T> gVar) {
        a aVar = new a(gVar);
        gVar.b(aVar);
        aVar.e(this.f2882b.b(new b(aVar)));
    }
}

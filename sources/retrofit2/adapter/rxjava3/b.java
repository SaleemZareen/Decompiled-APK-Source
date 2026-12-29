package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.s;

/* JADX INFO: compiled from: CallEnqueueObservable.java */
/* JADX INFO: loaded from: classes2.dex */
final class b<T> extends c.a.a.b.e<s<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final retrofit2.d<T> f12807a;

    /* JADX INFO: compiled from: CallEnqueueObservable.java */
    private static final class a<T> implements c.a.a.c.c, retrofit2.f<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final retrofit2.d<?> f12808f;
        private final c.a.a.b.g<? super s<T>> g;
        private volatile boolean h;
        boolean i = false;

        a(retrofit2.d<?> dVar, c.a.a.b.g<? super s<T>> gVar) {
            this.f12808f = dVar;
            this.g = gVar;
        }

        @Override // retrofit2.f
        public void a(retrofit2.d<T> dVar, s<T> sVar) {
            if (this.h) {
                return;
            }
            try {
                this.g.d(sVar);
                if (this.h) {
                    return;
                }
                this.i = true;
                this.g.a();
            } catch (Throwable th) {
                io.reactivex.rxjava3.exceptions.a.b(th);
                if (this.i) {
                    c.a.a.f.a.o(th);
                    return;
                }
                if (this.h) {
                    return;
                }
                try {
                    this.g.c(th);
                } catch (Throwable th2) {
                    io.reactivex.rxjava3.exceptions.a.b(th2);
                    c.a.a.f.a.o(new CompositeException(th, th2));
                }
            }
        }

        @Override // retrofit2.f
        public void b(retrofit2.d<T> dVar, Throwable th) {
            if (dVar.x()) {
                return;
            }
            try {
                this.g.c(th);
            } catch (Throwable th2) {
                io.reactivex.rxjava3.exceptions.a.b(th2);
                c.a.a.f.a.o(new CompositeException(th, th2));
            }
        }

        public boolean c() {
            return this.h;
        }

        @Override // c.a.a.c.c
        public void g() {
            this.h = true;
            this.f12808f.cancel();
        }
    }

    b(retrofit2.d<T> dVar) {
        this.f12807a = dVar;
    }

    @Override // c.a.a.b.e
    protected void i(c.a.a.b.g<? super s<T>> gVar) {
        retrofit2.d<T> dVarClone = this.f12807a.clone();
        a aVar = new a(dVarClone, gVar);
        gVar.b(aVar);
        if (aVar.c()) {
            return;
        }
        dVarClone.B1(aVar);
    }
}

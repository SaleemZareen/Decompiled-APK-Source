package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.s;

/* JADX INFO: compiled from: ResultObservable.java */
/* JADX INFO: loaded from: classes2.dex */
final class e<T> extends c.a.a.b.e<d<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.a.a.b.e<s<T>> f12811a;

    /* JADX INFO: compiled from: ResultObservable.java */
    private static class a<R> implements c.a.a.b.g<s<R>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c.a.a.b.g<? super d<R>> f12812f;

        a(c.a.a.b.g<? super d<R>> gVar) {
            this.f12812f = gVar;
        }

        @Override // c.a.a.b.g
        public void a() {
            this.f12812f.a();
        }

        @Override // c.a.a.b.g
        public void b(c.a.a.c.c cVar) {
            this.f12812f.b(cVar);
        }

        @Override // c.a.a.b.g
        public void c(Throwable th) {
            try {
                this.f12812f.d(d.a(th));
                this.f12812f.a();
            } catch (Throwable th2) {
                try {
                    this.f12812f.c(th2);
                } catch (Throwable th3) {
                    io.reactivex.rxjava3.exceptions.a.b(th3);
                    c.a.a.f.a.o(new CompositeException(th2, th3));
                }
            }
        }

        @Override // c.a.a.b.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(s<R> sVar) {
            this.f12812f.d(d.b(sVar));
        }
    }

    e(c.a.a.b.e<s<T>> eVar) {
        this.f12811a = eVar;
    }

    @Override // c.a.a.b.e
    protected void i(c.a.a.b.g<? super d<T>> gVar) {
        this.f12811a.a(new a(gVar));
    }
}

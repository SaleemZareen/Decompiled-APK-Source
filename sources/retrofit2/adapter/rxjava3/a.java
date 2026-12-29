package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.s;

/* JADX INFO: compiled from: BodyObservable.java */
/* JADX INFO: loaded from: classes2.dex */
final class a<T> extends c.a.a.b.e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.a.a.b.e<s<T>> f12805a;

    /* JADX INFO: renamed from: retrofit2.adapter.rxjava3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BodyObservable.java */
    private static class C0361a<R> implements c.a.a.b.g<s<R>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c.a.a.b.g<? super R> f12806f;
        private boolean g;

        C0361a(c.a.a.b.g<? super R> gVar) {
            this.f12806f = gVar;
        }

        @Override // c.a.a.b.g
        public void a() {
            if (this.g) {
                return;
            }
            this.f12806f.a();
        }

        @Override // c.a.a.b.g
        public void b(c.a.a.c.c cVar) {
            this.f12806f.b(cVar);
        }

        @Override // c.a.a.b.g
        public void c(Throwable th) {
            if (!this.g) {
                this.f12806f.c(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            c.a.a.f.a.o(assertionError);
        }

        @Override // c.a.a.b.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(s<R> sVar) {
            if (sVar.d()) {
                this.f12806f.d(sVar.a());
                return;
            }
            this.g = true;
            HttpException httpException = new HttpException(sVar);
            try {
                this.f12806f.c(httpException);
            } catch (Throwable th) {
                io.reactivex.rxjava3.exceptions.a.b(th);
                c.a.a.f.a.o(new CompositeException(httpException, th));
            }
        }
    }

    a(c.a.a.b.e<s<T>> eVar) {
        this.f12805a = eVar;
    }

    @Override // c.a.a.b.e
    protected void i(c.a.a.b.g<? super T> gVar) {
        this.f12805a.a(new C0361a(gVar));
    }
}

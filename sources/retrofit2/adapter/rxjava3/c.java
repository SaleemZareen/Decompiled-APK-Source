package retrofit2.adapter.rxjava3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.s;

/* JADX INFO: compiled from: CallExecuteObservable.java */
/* JADX INFO: loaded from: classes2.dex */
final class c<T> extends c.a.a.b.e<s<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final retrofit2.d<T> f12809a;

    /* JADX INFO: compiled from: CallExecuteObservable.java */
    private static final class a implements c.a.a.c.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final retrofit2.d<?> f12810f;
        private volatile boolean g;

        a(retrofit2.d<?> dVar) {
            this.f12810f = dVar;
        }

        public boolean a() {
            return this.g;
        }

        @Override // c.a.a.c.c
        public void g() {
            this.g = true;
            this.f12810f.cancel();
        }
    }

    c(retrofit2.d<T> dVar) {
        this.f12809a = dVar;
    }

    @Override // c.a.a.b.e
    protected void i(c.a.a.b.g<? super s<T>> gVar) {
        boolean z;
        retrofit2.d<T> dVarClone = this.f12809a.clone();
        a aVar = new a(dVarClone);
        gVar.b(aVar);
        if (aVar.a()) {
            return;
        }
        try {
            s<T> sVarJ = dVarClone.j();
            if (!aVar.a()) {
                gVar.d(sVarJ);
            }
            if (aVar.a()) {
                return;
            }
            try {
                gVar.a();
            } catch (Throwable th) {
                th = th;
                z = true;
                io.reactivex.rxjava3.exceptions.a.b(th);
                if (z) {
                    c.a.a.f.a.o(th);
                    return;
                }
                if (aVar.a()) {
                    return;
                }
                try {
                    gVar.c(th);
                } catch (Throwable th2) {
                    io.reactivex.rxjava3.exceptions.a.b(th2);
                    c.a.a.f.a.o(new CompositeException(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}

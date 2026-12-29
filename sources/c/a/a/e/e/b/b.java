package c.a.a.e.e.b;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableFromCallable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b<T> extends c.a.a.b.e<T> implements c.a.a.d.e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends T> f2876a;

    public b(Callable<? extends T> callable) {
        this.f2876a = callable;
    }

    @Override // c.a.a.d.e
    public T get() throws Exception {
        T tCall = this.f2876a.call();
        c.a.a.e.h.a.b(tCall, "The Callable returned a null value.");
        return tCall;
    }

    @Override // c.a.a.b.e
    public void i(c.a.a.b.g<? super T> gVar) {
        c.a.a.e.d.b bVar = new c.a.a.e.d.b(gVar);
        gVar.b(bVar);
        if (bVar.f()) {
            return;
        }
        try {
            T tCall = this.f2876a.call();
            c.a.a.e.h.a.b(tCall, "Callable returned a null value.");
            bVar.e(tCall);
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.a.b(th);
            if (bVar.f()) {
                c.a.a.f.a.o(th);
            } else {
                gVar.c(th);
            }
        }
    }
}

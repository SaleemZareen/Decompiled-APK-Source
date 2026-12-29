package c.a.a.e.a;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public enum a implements c.a.a.c.c {
    DISPOSED;

    public static boolean a(AtomicReference<c.a.a.c.c> atomicReference) {
        c.a.a.c.c andSet;
        c.a.a.c.c cVar = atomicReference.get();
        a aVar = DISPOSED;
        if (cVar == aVar || (andSet = atomicReference.getAndSet(aVar)) == aVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.g();
        return true;
    }

    public static void h() {
        c.a.a.f.a.o(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean i(AtomicReference<c.a.a.c.c> atomicReference, c.a.a.c.c cVar) {
        Objects.requireNonNull(cVar, "d is null");
        if (atomicReference.compareAndSet(null, cVar)) {
            return true;
        }
        cVar.g();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        h();
        return false;
    }

    public static boolean k(c.a.a.c.c cVar, c.a.a.c.c cVar2) {
        if (cVar2 == null) {
            c.a.a.f.a.o(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.g();
        h();
        return false;
    }

    @Override // c.a.a.c.c
    public void g() {
    }
}

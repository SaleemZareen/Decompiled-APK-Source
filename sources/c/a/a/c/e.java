package c.a.a.c;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ReferenceDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class e<T> extends AtomicReference<T> implements c {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(T t) {
        super(t);
        Objects.requireNonNull(t, "value is null");
    }

    public final boolean a() {
        return get() == null;
    }

    protected abstract void b(T t);

    @Override // c.a.a.c.c
    public final void g() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        b(andSet);
    }
}

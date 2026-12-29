package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
final class j<T> implements c<T>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private kotlin.n.b.a<? extends T> f12213f;
    private volatile Object g;
    private final Object h;

    public j(kotlin.n.b.a<? extends T> aVar, Object obj) {
        kotlin.n.c.f.c(aVar, "initializer");
        this.f12213f = aVar;
        this.g = k.f12214a;
        this.h = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new a(getValue());
    }

    public boolean a() {
        return this.g != k.f12214a;
    }

    @Override // kotlin.c
    public T getValue() {
        T t;
        T t2 = (T) this.g;
        k kVar = k.f12214a;
        if (t2 != kVar) {
            return t2;
        }
        synchronized (this.h) {
            t = (T) this.g;
            if (t == kVar) {
                kotlin.n.b.a<? extends T> aVar = this.f12213f;
                if (aVar == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                T tA = aVar.a();
                this.g = tA;
                this.f12213f = null;
                t = tA;
            }
        }
        return t;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ j(kotlin.n.b.a aVar, Object obj, int i, kotlin.n.c.d dVar) {
        this(aVar, (i & 2) != 0 ? null : obj);
    }
}

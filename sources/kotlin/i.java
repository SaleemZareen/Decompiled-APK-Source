package kotlin;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static final Object a(Throwable th) {
        kotlin.n.c.f.c(th, "exception");
        return new h.b(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof h.b) {
            throw ((h.b) obj).f12212f;
        }
    }
}

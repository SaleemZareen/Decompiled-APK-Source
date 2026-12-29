package b.d.b.a.d;

/* JADX INFO: compiled from: Joiner.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.f f2794a;

    private o(com.google.common.base.f fVar) {
        this.f2794a = fVar;
    }

    public static o b(char c2) {
        return new o(com.google.common.base.f.e(c2));
    }

    public final String a(Iterable<?> iterable) {
        return this.f2794a.c(iterable);
    }
}

package kotlin.m.e.a;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements kotlin.m.a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f12220f = new b();

    private b() {
    }

    @Override // kotlin.m.a
    public void a(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // kotlin.m.a
    public kotlin.m.c c() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}

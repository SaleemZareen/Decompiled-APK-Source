package b.d.a.c.c;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f2440a;

    /* JADX INFO: renamed from: b.d.a.c.c.a$a, reason: collision with other inner class name */
    @Deprecated
    public static class C0086a extends a<Boolean> {
        public C0086a(int i, String str, Boolean bool) {
            super(i, str, bool);
        }
    }

    private a(int i, String str, T t) {
        this.f2440a = t;
        c.a().a(this);
    }

    @Deprecated
    public static C0086a a(int i, String str, Boolean bool) {
        return new C0086a(i, str, bool);
    }
}

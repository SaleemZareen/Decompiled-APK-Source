package kotlin.n.c;

/* JADX INFO: compiled from: ClassReference.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements kotlin.o.b<Object>, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f12229a;

    public c(Class<?> cls) {
        f.c(cls, "jClass");
        this.f12229a = cls;
    }

    @Override // kotlin.n.c.b
    public Class<?> a() {
        return this.f12229a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && f.a(kotlin.n.a.a(this), kotlin.n.a.a((kotlin.o.b) obj));
    }

    public int hashCode() {
        return kotlin.n.a.a(this).hashCode();
    }

    public String toString() {
        return a().toString() + " (Kotlin reflection is not available)";
    }
}

package b.d.a.a.i.u.a;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<T>] */
/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f2339a;

    private c(T t) {
        this.f2339a = t;
    }

    public static <T> b<T> a(T t) {
        d.c(t, "instance cannot be null");
        return new c(t);
    }

    @Override // d.a.a
    public T get() {
        return this.f2339a;
    }
}

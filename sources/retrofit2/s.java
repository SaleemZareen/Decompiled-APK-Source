package retrofit2;

import e.i0;
import e.j0;
import java.util.Objects;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f12930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f12931b;

    private s(i0 i0Var, T t, j0 j0Var) {
        this.f12930a = i0Var;
        this.f12931b = t;
    }

    public static <T> s<T> c(j0 j0Var, i0 i0Var) {
        Objects.requireNonNull(j0Var, "body == null");
        Objects.requireNonNull(i0Var, "rawResponse == null");
        if (i0Var.j()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new s<>(i0Var, null, j0Var);
    }

    public static <T> s<T> f(T t, i0 i0Var) {
        Objects.requireNonNull(i0Var, "rawResponse == null");
        if (i0Var.j()) {
            return new s<>(i0Var, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.f12931b;
    }

    public int b() {
        return this.f12930a.d();
    }

    public boolean d() {
        return this.f12930a.j();
    }

    public String e() {
        return this.f12930a.k();
    }

    public String toString() {
        return this.f12930a.toString();
    }
}

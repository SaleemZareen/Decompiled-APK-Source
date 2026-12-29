package com.google.firebase.components;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f8083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8085c;

    private q(Class<?> cls, int i, int i2) {
        y.c(cls, "Null dependency anInterface.");
        this.f8083a = cls;
        this.f8084b = i;
        this.f8085c = i2;
    }

    private static String a(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    public static q g(Class<?> cls) {
        return new q(cls, 0, 0);
    }

    public static q h(Class<?> cls) {
        return new q(cls, 0, 1);
    }

    public static q i(Class<?> cls) {
        return new q(cls, 1, 0);
    }

    public static q j(Class<?> cls) {
        return new q(cls, 1, 1);
    }

    public static q k(Class<?> cls) {
        return new q(cls, 2, 0);
    }

    public Class<?> b() {
        return this.f8083a;
    }

    public boolean c() {
        return this.f8085c == 2;
    }

    public boolean d() {
        return this.f8085c == 0;
    }

    public boolean e() {
        return this.f8084b == 1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f8083a == qVar.f8083a && this.f8084b == qVar.f8084b && this.f8085c == qVar.f8085c;
    }

    public boolean f() {
        return this.f8084b == 2;
    }

    public int hashCode() {
        return ((((this.f8083a.hashCode() ^ 1000003) * 1000003) ^ this.f8084b) * 1000003) ^ this.f8085c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f8083a);
        sb.append(", type=");
        int i = this.f8084b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(a(this.f8085c));
        sb.append("}");
        return sb.toString();
    }
}

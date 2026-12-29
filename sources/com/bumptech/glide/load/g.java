package com.bumptech.glide.load;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes.dex */
public final class g<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f3348e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f3349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f3350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f3352d;

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.g.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    private g(String str, T t, b<T> bVar) {
        com.bumptech.glide.r.j.b(str);
        this.f3351c = str;
        this.f3349a = t;
        com.bumptech.glide.r.j.d(bVar);
        this.f3350b = bVar;
    }

    public static <T> g<T> a(String str, T t, b<T> bVar) {
        return new g<>(str, t, bVar);
    }

    private static <T> b<T> b() {
        return (b<T>) f3348e;
    }

    private byte[] d() {
        if (this.f3352d == null) {
            this.f3352d = this.f3351c.getBytes(f.f3347a);
        }
        return this.f3352d;
    }

    public static <T> g<T> e(String str) {
        return new g<>(str, null, b());
    }

    public static <T> g<T> f(String str, T t) {
        return new g<>(str, t, b());
    }

    public T c() {
        return this.f3349a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f3351c.equals(((g) obj).f3351c);
        }
        return false;
    }

    public void g(T t, MessageDigest messageDigest) {
        this.f3350b.a(d(), t, messageDigest);
    }

    public int hashCode() {
        return this.f3351c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f3351c + "'}";
    }
}

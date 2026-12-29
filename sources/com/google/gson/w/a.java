package com.google.gson.w;

import com.google.gson.v.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: TypeToken.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class<? super T> f9729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Type f9730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f9731c;

    protected a() {
        Type typeD = d(a.class);
        this.f9730b = typeD;
        this.f9729a = (Class<? super T>) b.k(typeD);
        this.f9731c = typeD.hashCode();
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    static Type d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return b.b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    public final Class<? super T> c() {
        return this.f9729a;
    }

    public final Type e() {
        return this.f9730b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.f(this.f9730b, ((a) obj).f9730b);
    }

    public final int hashCode() {
        return this.f9731c;
    }

    public final String toString() {
        return b.u(this.f9730b);
    }

    a(Type type) {
        com.google.gson.v.a.b(type);
        Type typeB = b.b(type);
        this.f9730b = typeB;
        this.f9729a = (Class<? super T>) b.k(typeB);
        this.f9731c = typeB.hashCode();
    }
}

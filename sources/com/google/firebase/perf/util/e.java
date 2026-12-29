package com.google.firebase.perf.util;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: Optional.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f9494a;

    private e() {
        this.f9494a = null;
    }

    public static <T> e<T> a() {
        return new e<>();
    }

    public static <T> e<T> b(T t) {
        return t == null ? a() : e(t);
    }

    public static <T> e<T> e(T t) {
        return new e<>(t);
    }

    public T c() {
        T t = this.f9494a;
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean d() {
        return this.f9494a != null;
    }

    private e(T t) {
        Objects.requireNonNull(t, "value for optional is empty.");
        this.f9494a = t;
    }
}

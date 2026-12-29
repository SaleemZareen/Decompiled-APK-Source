package com.fasterxml.jackson.core.o;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: BufferRecyclers.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f4323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<a>> f4324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<com.fasterxml.jackson.core.io.e>> f4325c;

    static {
        f4323a = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers")) ? j.a() : null;
        f4324b = new ThreadLocal<>();
        f4325c = new ThreadLocal<>();
    }

    public static byte[] a(String str) {
        return c().c(str);
    }

    public static a b() {
        ThreadLocal<SoftReference<a>> threadLocal = f4324b;
        SoftReference<a> softReference = threadLocal.get();
        a aVar = softReference == null ? null : softReference.get();
        if (aVar == null) {
            aVar = new a();
            j jVar = f4323a;
            threadLocal.set(jVar != null ? jVar.c(aVar) : new SoftReference<>(aVar));
        }
        return aVar;
    }

    public static com.fasterxml.jackson.core.io.e c() {
        ThreadLocal<SoftReference<com.fasterxml.jackson.core.io.e>> threadLocal = f4325c;
        SoftReference<com.fasterxml.jackson.core.io.e> softReference = threadLocal.get();
        com.fasterxml.jackson.core.io.e eVar = softReference == null ? null : softReference.get();
        if (eVar != null) {
            return eVar;
        }
        com.fasterxml.jackson.core.io.e eVar2 = new com.fasterxml.jackson.core.io.e();
        threadLocal.set(new SoftReference<>(eVar2));
        return eVar2;
    }
}

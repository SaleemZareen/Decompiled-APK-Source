package com.fasterxml.jackson.core.o;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ThreadLocalBufferManager.java */
/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<SoftReference<com.fasterxml.jackson.core.o.a>, Boolean> f4338a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<com.fasterxml.jackson.core.o.a> f4339b = new ReferenceQueue<>();

    /* JADX INFO: compiled from: ThreadLocalBufferManager.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f4340a = new j();
    }

    j() {
    }

    public static j a() {
        return a.f4340a;
    }

    private void b() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f4339b.poll();
            if (softReference == null) {
                return;
            } else {
                this.f4338a.remove(softReference);
            }
        }
    }

    public SoftReference<com.fasterxml.jackson.core.o.a> c(com.fasterxml.jackson.core.o.a aVar) {
        SoftReference<com.fasterxml.jackson.core.o.a> softReference = new SoftReference<>(aVar, this.f4339b);
        this.f4338a.put(softReference, Boolean.TRUE);
        b();
        return softReference;
    }
}

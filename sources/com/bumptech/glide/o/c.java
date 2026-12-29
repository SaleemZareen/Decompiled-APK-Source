package com.bumptech.glide.o;

import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.n.h.g;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s<?, ?, ?> f3588c = new s<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.e.a<com.bumptech.glide.r.i, s<?, ?, ?>> f3589a = new a.e.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<com.bumptech.glide.r.i> f3590b = new AtomicReference<>();

    private com.bumptech.glide.r.i b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        com.bumptech.glide.r.i andSet = this.f3590b.getAndSet(null);
        if (andSet == null) {
            andSet = new com.bumptech.glide.r.i();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> s<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        s<Data, TResource, Transcode> sVar;
        com.bumptech.glide.r.i iVarB = b(cls, cls2, cls3);
        synchronized (this.f3589a) {
            sVar = (s) this.f3589a.get(iVarB);
        }
        this.f3590b.set(iVarB);
        return sVar;
    }

    public boolean c(s<?, ?, ?> sVar) {
        return f3588c.equals(sVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, s<?, ?, ?> sVar) {
        synchronized (this.f3589a) {
            a.e.a<com.bumptech.glide.r.i, s<?, ?, ?>> aVar = this.f3589a;
            com.bumptech.glide.r.i iVar = new com.bumptech.glide.r.i(cls, cls2, cls3);
            if (sVar == null) {
                sVar = f3588c;
            }
            aVar.put(iVar, sVar);
        }
    }
}

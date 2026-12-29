package com.bumptech.glide.o;

import com.bumptech.glide.r.i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ModelToResourceClassCache.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<i> f3591a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.e.a<i, List<Class<?>>> f3592b = new a.e.a<>();

    public List<Class<?>> a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        i andSet = this.f3591a.getAndSet(null);
        if (andSet == null) {
            andSet = new i(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f3592b) {
            list = this.f3592b.get(andSet);
        }
        this.f3591a.set(andSet);
        return list;
    }

    public void b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f3592b) {
            this.f3592b.put(new i(cls, cls2, cls3), list);
        }
    }
}

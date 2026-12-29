package com.bumptech.glide.load.n.h;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TranscoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?, ?>> f3555a = new ArrayList();

    /* JADX INFO: compiled from: TranscoderRegistry.java */
    private static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Z> f3556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<R> f3557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e<Z, R> f3558c;

        a(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
            this.f3556a = cls;
            this.f3557b = cls2;
            this.f3558c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f3556a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f3557b);
        }
    }

    public synchronized <Z, R> e<Z, R> a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        Iterator<a<?, ?>> it = this.f3555a.iterator();
        while (true) {
            if (!it.hasNext()) {
                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
            }
            a<?, ?> next = it.next();
            if (next.a(cls, cls2)) {
                return (e<Z, R>) next.f3558c;
            }
        }
    }

    public synchronized <Z, R> List<Class<R>> b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<a<?, ?>> it = this.f3555a.iterator();
        while (it.hasNext()) {
            if (it.next().a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void c(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
        this.f3555a.add(new a<>(cls, cls2, eVar));
    }
}

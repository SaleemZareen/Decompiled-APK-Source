package com.bumptech.glide.o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0130a<?>> f3584a = new ArrayList();

    /* JADX INFO: renamed from: com.bumptech.glide.o.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0130a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f3585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.d<T> f3586b;

        C0130a(Class<T> cls, com.bumptech.glide.load.d<T> dVar) {
            this.f3585a = cls;
            this.f3586b = dVar;
        }

        boolean a(Class<?> cls) {
            return this.f3585a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, com.bumptech.glide.load.d<T> dVar) {
        this.f3584a.add(new C0130a<>(cls, dVar));
    }

    public synchronized <T> com.bumptech.glide.load.d<T> b(Class<T> cls) {
        Iterator<C0130a<?>> it = this.f3584a.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            C0130a<?> next = it.next();
            if (next.a(cls)) {
                return (com.bumptech.glide.load.d<T>) next.f3586b;
            }
        }
    }
}

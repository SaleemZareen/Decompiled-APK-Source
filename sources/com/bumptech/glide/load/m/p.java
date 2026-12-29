package com.bumptech.glide.load.m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ModelLoaderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f3412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3413b;

    /* JADX INFO: compiled from: ModelLoaderRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0126a<?>> f3414a = new HashMap();

        /* JADX INFO: renamed from: com.bumptech.glide.load.m.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelLoaderRegistry.java */
        private static class C0126a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<n<Model, ?>> f3415a;

            public C0126a(List<n<Model, ?>> list) {
                this.f3415a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f3414a.clear();
        }

        public <Model> List<n<Model, ?>> b(Class<Model> cls) {
            C0126a<?> c0126a = this.f3414a.get(cls);
            if (c0126a == null) {
                return null;
            }
            return (List<n<Model, ?>>) c0126a.f3415a;
        }

        public <Model> void c(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f3414a.put(cls, new C0126a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public p(a.h.k.e<List<Throwable>> eVar) {
        this(new r(eVar));
    }

    private static <A> Class<A> b(A a2) {
        return (Class<A>) a2.getClass();
    }

    private synchronized <A> List<n<A, ?>> e(Class<A> cls) {
        List<n<A, ?>> listB;
        listB = this.f3413b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f3412a.e(cls));
            this.f3413b.c(cls, listB);
        }
        return listB;
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        this.f3412a.b(cls, cls2, oVar);
        this.f3413b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.f3412a.g(cls);
    }

    public <A> List<n<A, ?>> d(A a2) {
        List<n<A, ?>> listE = e(b(a2));
        int size = listE.size();
        List<n<A, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            n<A, ?> nVar = listE.get(i);
            if (nVar.b(a2)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(nVar);
            }
        }
        return listEmptyList;
    }

    private p(r rVar) {
        this.f3413b = new a();
        this.f3412a = rVar;
    }
}

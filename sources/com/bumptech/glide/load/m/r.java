package com.bumptech.glide.load.m;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiModelLoaderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f3419e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n<Object, Object> f3420f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f3421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f3422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f3423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a.h.k.e<List<Throwable>> f3424d;

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class a implements n<Object, Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.m.n
        public n.a<Object> a(Object obj, int i, int i2, com.bumptech.glide.load.h hVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.m.n
        public boolean b(Object obj) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f3425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f3426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o<? extends Model, ? extends Data> f3427c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.f3425a = cls;
            this.f3426b = cls2;
            this.f3427c = oVar;
        }

        public boolean a(Class<?> cls) {
            return this.f3425a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.f3426b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    static class c {
        c() {
        }

        public <Model, Data> q<Model, Data> a(List<n<Model, Data>> list, a.h.k.e<List<Throwable>> eVar) {
            return new q<>(list, eVar);
        }
    }

    public r(a.h.k.e<List<Throwable>> eVar) {
        this(eVar, f3419e);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, oVar);
        List<b<?, ?>> list = this.f3421a;
        list.add(z ? list.size() : 0, bVar);
    }

    private <Model, Data> n<Model, Data> c(b<?, ?> bVar) {
        Object objB = bVar.f3427c.b(this);
        com.bumptech.glide.r.j.d(objB);
        return (n) objB;
    }

    private static <Model, Data> n<Model, Data> f() {
        return (n<Model, Data>) f3420f;
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    public synchronized <Model, Data> n<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f3421a) {
                if (this.f3423c.contains(bVar)) {
                    z = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f3423c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f3423c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f3422b.a(arrayList, this.f3424d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z) {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f3423c.clear();
            throw th;
        }
    }

    synchronized <Model> List<n<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f3421a) {
                if (!this.f3423c.contains(bVar) && bVar.a(cls)) {
                    this.f3423c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f3423c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f3423c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f3421a) {
            if (!arrayList.contains(bVar.f3426b) && bVar.a(cls)) {
                arrayList.add(bVar.f3426b);
            }
        }
        return arrayList;
    }

    r(a.h.k.e<List<Throwable>> eVar, c cVar) {
        this.f3421a = new ArrayList();
        this.f3423c = new HashSet();
        this.f3424d = eVar;
        this.f3422b = cVar;
    }
}

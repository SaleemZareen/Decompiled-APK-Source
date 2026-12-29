package com.bumptech.glide.r.l;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g<Object> f3648a = new C0134a();

    /* JADX INFO: renamed from: com.bumptech.glide.r.l.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0134a implements g<Object> {
        C0134a() {
        }

        @Override // com.bumptech.glide.r.l.a.g
        public void a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // com.bumptech.glide.r.l.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<T> a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // com.bumptech.glide.r.l.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface d<T> {
        T a();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    private static final class e<T> implements a.h.k.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<T> f3649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f3650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a.h.k.e<T> f3651c;

        e(a.h.k.e<T> eVar, d<T> dVar, g<T> gVar) {
            this.f3651c = eVar;
            this.f3649a = dVar;
            this.f3650b = gVar;
        }

        @Override // a.h.k.e
        public boolean a(T t) {
            if (t instanceof f) {
                ((f) t).i().b(true);
            }
            this.f3650b.a(t);
            return this.f3651c.a(t);
        }

        @Override // a.h.k.e
        public T b() {
            T tB = this.f3651c.b();
            if (tB == null) {
                tB = this.f3649a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof f) {
                ((f) tB).i().b(false);
            }
            return tB;
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface f {
        com.bumptech.glide.r.l.c i();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(T t);
    }

    private static <T extends f> a.h.k.e<T> a(a.h.k.e<T> eVar, d<T> dVar) {
        return b(eVar, dVar, c());
    }

    private static <T> a.h.k.e<T> b(a.h.k.e<T> eVar, d<T> dVar, g<T> gVar) {
        return new e(eVar, dVar, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) f3648a;
    }

    public static <T extends f> a.h.k.e<T> d(int i, d<T> dVar) {
        return a(new a.h.k.g(i), dVar);
    }

    public static <T> a.h.k.e<List<T>> e() {
        return f(20);
    }

    public static <T> a.h.k.e<List<T>> f(int i) {
        return b(new a.h.k.g(i), new b(), new c());
    }
}

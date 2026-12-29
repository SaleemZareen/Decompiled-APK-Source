package com.bumptech.glide.load.engine.z;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements com.bumptech.glide.load.engine.z.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<a, Object> f3322a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3323b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f3324c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.bumptech.glide.load.engine.z.a<?>> f3325d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3327f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f3328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f3330c;

        a(b bVar) {
            this.f3328a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.z.m
        public void a() {
            this.f3328a.c(this);
        }

        void b(int i, Class<?> cls) {
            this.f3329b = i;
            this.f3330c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3329b == aVar.f3329b && this.f3330c == aVar.f3330c;
        }

        public int hashCode() {
            int i = this.f3329b * 31;
            Class<?> cls = this.f3330c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f3329b + "array=" + this.f3330c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends d<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.z.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i, cls);
            return aVarB;
        }
    }

    public j(int i) {
        this.f3326e = i;
    }

    private void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = (Integer) navigableMapM.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    private void g() {
        h(this.f3326e);
    }

    private void h(int i) {
        while (this.f3327f > i) {
            Object objF = this.f3322a.f();
            com.bumptech.glide.r.j.d(objF);
            com.bumptech.glide.load.engine.z.a aVarI = i(objF);
            this.f3327f -= aVarI.b(objF) * aVarI.c();
            f(aVarI.b(objF), objF.getClass());
            if (Log.isLoggable(aVarI.a(), 2)) {
                Log.v(aVarI.a(), "evicted: " + aVarI.b(objF));
            }
        }
    }

    private <T> com.bumptech.glide.load.engine.z.a<T> i(T t) {
        return j(t.getClass());
    }

    private <T> com.bumptech.glide.load.engine.z.a<T> j(Class<T> cls) {
        com.bumptech.glide.load.engine.z.a<T> gVar = (com.bumptech.glide.load.engine.z.a) this.f3325d.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new i();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                gVar = new g();
            }
            this.f3325d.put(cls, gVar);
        }
        return gVar;
    }

    private <T> T k(a aVar) {
        return (T) this.f3322a.a(aVar);
    }

    private <T> T l(a aVar, Class<T> cls) {
        com.bumptech.glide.load.engine.z.a<T> aVarJ = j(cls);
        T t = (T) k(aVar);
        if (t != null) {
            this.f3327f -= aVarJ.b(t) * aVarJ.c();
            f(aVarJ.b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(aVarJ.a(), 2)) {
            Log.v(aVarJ.a(), "Allocated " + aVar.f3329b + " bytes");
        }
        return aVarJ.newArray(aVar.f3329b);
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f3324c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3324c.put(cls, treeMap);
        return treeMap;
    }

    private boolean n() {
        int i = this.f3327f;
        return i == 0 || this.f3326e / i >= 2;
    }

    private boolean o(int i) {
        return i <= this.f3326e / 2;
    }

    private boolean p(int i, Integer num) {
        return num != null && (n() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                h(this.f3326e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized void b() {
        h(0);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized <T> T c(int i, Class<T> cls) {
        return (T) l(this.f3323b.e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        com.bumptech.glide.load.engine.z.a<T> aVarJ = j(cls);
        int iB = aVarJ.b(t);
        int iC = aVarJ.c() * iB;
        if (o(iC)) {
            a aVarE = this.f3323b.e(iB, cls);
            this.f3322a.d(aVarE, t);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = (Integer) navigableMapM.get(Integer.valueOf(aVarE.f3329b));
            Integer numValueOf = Integer.valueOf(aVarE.f3329b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f3327f += iC;
            g();
        }
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized <T> T e(int i, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i));
        return (T) l(p(i, numCeilingKey) ? this.f3323b.e(numCeilingKey.intValue(), cls) : this.f3323b.e(i, cls), cls);
    }
}

package com.bumptech.glide.load.engine;

import com.bumptech.glide.Registry;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.bumptech.glide.load.m.n.a<?>> f3231a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.load.f> f3232b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f3233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f3234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3236f;
    private Class<?> g;
    private h.e h;
    private com.bumptech.glide.load.h i;
    private Map<Class<?>, com.bumptech.glide.load.k<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private com.bumptech.glide.load.f n;
    private com.bumptech.glide.g o;
    private j p;
    private boolean q;
    private boolean r;

    g() {
    }

    void a() {
        this.f3233c = null;
        this.f3234d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.f3231a.clear();
        this.l = false;
        this.f3232b.clear();
        this.m = false;
    }

    com.bumptech.glide.load.engine.z.b b() {
        return this.f3233c.b();
    }

    List<com.bumptech.glide.load.f> c() {
        if (!this.m) {
            this.m = true;
            this.f3232b.clear();
            List<com.bumptech.glide.load.m.n.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                com.bumptech.glide.load.m.n.a<?> aVar = listG.get(i);
                if (!this.f3232b.contains(aVar.f3409a)) {
                    this.f3232b.add(aVar.f3409a);
                }
                for (int i2 = 0; i2 < aVar.f3410b.size(); i2++) {
                    if (!this.f3232b.contains(aVar.f3410b.get(i2))) {
                        this.f3232b.add(aVar.f3410b.get(i2));
                    }
                }
            }
        }
        return this.f3232b;
    }

    com.bumptech.glide.load.engine.a0.a d() {
        return this.h.a();
    }

    j e() {
        return this.p;
    }

    int f() {
        return this.f3236f;
    }

    List<com.bumptech.glide.load.m.n.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.f3231a.clear();
            List listI = this.f3233c.h().i(this.f3234d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                com.bumptech.glide.load.m.n.a<?> aVarA = ((com.bumptech.glide.load.m.n) listI.get(i)).a(this.f3234d, this.f3235e, this.f3236f, this.i);
                if (aVarA != null) {
                    this.f3231a.add(aVarA);
                }
            }
        }
        return this.f3231a;
    }

    <Data> s<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f3233c.h().h(cls, this.g, this.k);
    }

    Class<?> i() {
        return this.f3234d.getClass();
    }

    List<com.bumptech.glide.load.m.n<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f3233c.h().i(file);
    }

    com.bumptech.glide.load.h k() {
        return this.i;
    }

    com.bumptech.glide.g l() {
        return this.o;
    }

    List<Class<?>> m() {
        return this.f3233c.h().j(this.f3234d.getClass(), this.g, this.k);
    }

    <Z> com.bumptech.glide.load.j<Z> n(u<Z> uVar) {
        return this.f3233c.h().k(uVar);
    }

    com.bumptech.glide.load.f o() {
        return this.n;
    }

    <X> com.bumptech.glide.load.d<X> p(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.f3233c.h().m(x);
    }

    Class<?> q() {
        return this.k;
    }

    <Z> com.bumptech.glide.load.k<Z> r(Class<Z> cls) {
        com.bumptech.glide.load.k<Z> kVar = (com.bumptech.glide.load.k) this.j.get(cls);
        if (kVar == null) {
            for (Map.Entry<Class<?>, com.bumptech.glide.load.k<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    kVar = (com.bumptech.glide.load.k) entry.getValue();
                    break;
                }
            }
        }
        if (kVar != null) {
            return kVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return com.bumptech.glide.load.n.b.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int s() {
        return this.f3235e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void u(com.bumptech.glide.e eVar, Object obj, com.bumptech.glide.load.f fVar, int i, int i2, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, com.bumptech.glide.load.h hVar, Map<Class<?>, com.bumptech.glide.load.k<?>> map, boolean z, boolean z2, h.e eVar2) {
        this.f3233c = eVar;
        this.f3234d = obj;
        this.n = fVar;
        this.f3235e = i;
        this.f3236f = i2;
        this.p = jVar;
        this.g = cls;
        this.h = eVar2;
        this.k = cls2;
        this.o = gVar;
        this.i = hVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    boolean v(u<?> uVar) {
        return this.f3233c.h().n(uVar);
    }

    boolean w() {
        return this.r;
    }

    boolean x(com.bumptech.glide.load.f fVar) {
        List<com.bumptech.glide.load.m.n.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).f3409a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}

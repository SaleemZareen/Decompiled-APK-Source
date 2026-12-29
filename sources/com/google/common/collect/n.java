package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: MapMaker.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f7849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7850b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7851c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    o.p f7852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    o.p f7853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.google.common.base.d<Object> f7854f;

    @CanIgnoreReturnValue
    public n a(int i) {
        int i2 = this.f7851c;
        com.google.common.base.k.q(i2 == -1, "concurrency level was already set to %s", i2);
        com.google.common.base.k.d(i > 0);
        this.f7851c = i;
        return this;
    }

    int b() {
        int i = this.f7851c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    int c() {
        int i = this.f7850b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    com.google.common.base.d<Object> d() {
        return (com.google.common.base.d) com.google.common.base.g.a(this.f7854f, e().a());
    }

    o.p e() {
        return (o.p) com.google.common.base.g.a(this.f7852d, o.p.f7868f);
    }

    o.p f() {
        return (o.p) com.google.common.base.g.a(this.f7853e, o.p.f7868f);
    }

    @CanIgnoreReturnValue
    public n g(int i) {
        int i2 = this.f7850b;
        com.google.common.base.k.q(i2 == -1, "initial capacity was already set to %s", i2);
        com.google.common.base.k.d(i >= 0);
        this.f7850b = i;
        return this;
    }

    @CanIgnoreReturnValue
    n h(com.google.common.base.d<Object> dVar) {
        com.google.common.base.d<Object> dVar2 = this.f7854f;
        com.google.common.base.k.r(dVar2 == null, "key equivalence was already set to %s", dVar2);
        com.google.common.base.k.i(dVar);
        this.f7854f = dVar;
        this.f7849a = true;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> i() {
        return !this.f7849a ? new ConcurrentHashMap(c(), 0.75f, b()) : o.b(this);
    }

    n j(o.p pVar) {
        o.p pVar2 = this.f7852d;
        com.google.common.base.k.r(pVar2 == null, "Key strength was already set to %s", pVar2);
        com.google.common.base.k.i(pVar);
        this.f7852d = pVar;
        if (pVar != o.p.f7868f) {
            this.f7849a = true;
        }
        return this;
    }

    n k(o.p pVar) {
        o.p pVar2 = this.f7853e;
        com.google.common.base.k.r(pVar2 == null, "Value strength was already set to %s", pVar2);
        com.google.common.base.k.i(pVar);
        this.f7853e = pVar;
        if (pVar != o.p.f7868f) {
            this.f7849a = true;
        }
        return this;
    }

    @CanIgnoreReturnValue
    public n l() {
        j(o.p.g);
        return this;
    }

    public String toString() {
        com.google.common.base.g.b bVarB = com.google.common.base.g.b(this);
        int i = this.f7850b;
        if (i != -1) {
            bVarB.a("initialCapacity", i);
        }
        int i2 = this.f7851c;
        if (i2 != -1) {
            bVarB.a("concurrencyLevel", i2);
        }
        o.p pVar = this.f7852d;
        if (pVar != null) {
            bVarB.b("keyStrength", com.google.common.base.b.b(pVar.toString()));
        }
        o.p pVar2 = this.f7853e;
        if (pVar2 != null) {
            bVarB.b("valueStrength", com.google.common.base.b.b(pVar2.toString()));
        }
        if (this.f7854f != null) {
            bVarB.f("keyEquivalence");
        }
        return bVarB.toString();
    }
}

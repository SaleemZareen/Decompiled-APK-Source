package com.bumptech.glide.m;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.p.j.i<?>> f3582a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.m.i
    public void d() {
        Iterator it = com.bumptech.glide.r.k.i(this.f3582a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.p.j.i) it.next()).d();
        }
    }

    @Override // com.bumptech.glide.m.i
    public void f() {
        Iterator it = com.bumptech.glide.r.k.i(this.f3582a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.p.j.i) it.next()).f();
        }
    }

    @Override // com.bumptech.glide.m.i
    public void i() {
        Iterator it = com.bumptech.glide.r.k.i(this.f3582a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.p.j.i) it.next()).i();
        }
    }

    public void l() {
        this.f3582a.clear();
    }

    public List<com.bumptech.glide.p.j.i<?>> m() {
        return com.bumptech.glide.r.k.i(this.f3582a);
    }

    public void n(com.bumptech.glide.p.j.i<?> iVar) {
        this.f3582a.add(iVar);
    }

    public void o(com.bumptech.glide.p.j.i<?> iVar) {
        this.f3582a.remove(iVar);
    }
}

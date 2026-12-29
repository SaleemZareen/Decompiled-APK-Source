package com.bumptech.glide.m;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ActivityFragmentLifecycle.java */
/* JADX INFO: loaded from: classes.dex */
class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<i> f3560a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3562c;

    a() {
    }

    @Override // com.bumptech.glide.m.h
    public void a(i iVar) {
        this.f3560a.add(iVar);
        if (this.f3562c) {
            iVar.i();
        } else if (this.f3561b) {
            iVar.d();
        } else {
            iVar.f();
        }
    }

    @Override // com.bumptech.glide.m.h
    public void b(i iVar) {
        this.f3560a.remove(iVar);
    }

    void c() {
        this.f3562c = true;
        Iterator it = com.bumptech.glide.r.k.i(this.f3560a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).i();
        }
    }

    void d() {
        this.f3561b = true;
        Iterator it = com.bumptech.glide.r.k.i(this.f3560a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).d();
        }
    }

    void e() {
        this.f3561b = false;
        Iterator it = com.bumptech.glide.r.k.i(this.f3560a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).f();
        }
    }
}

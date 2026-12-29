package com.bumptech.glide.m;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.p.c> f3577a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.p.c> f3578b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3579c;

    private boolean a(com.bumptech.glide.p.c cVar, boolean z) {
        boolean z2 = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = this.f3577a.remove(cVar);
        if (!this.f3578b.remove(cVar) && !zRemove) {
            z2 = false;
        }
        if (z2) {
            cVar.clear();
            if (z) {
                cVar.d();
            }
        }
        return z2;
    }

    public boolean b(com.bumptech.glide.p.c cVar) {
        return a(cVar, true);
    }

    public void c() {
        Iterator it = com.bumptech.glide.r.k.i(this.f3577a).iterator();
        while (it.hasNext()) {
            a((com.bumptech.glide.p.c) it.next(), false);
        }
        this.f3578b.clear();
    }

    public void d() {
        this.f3579c = true;
        for (com.bumptech.glide.p.c cVar : com.bumptech.glide.r.k.i(this.f3577a)) {
            if (cVar.isRunning()) {
                cVar.clear();
                this.f3578b.add(cVar);
            }
        }
    }

    public void e() {
        for (com.bumptech.glide.p.c cVar : com.bumptech.glide.r.k.i(this.f3577a)) {
            if (!cVar.c() && !cVar.g()) {
                cVar.clear();
                if (this.f3579c) {
                    this.f3578b.add(cVar);
                } else {
                    cVar.j();
                }
            }
        }
    }

    public void f() {
        this.f3579c = false;
        for (com.bumptech.glide.p.c cVar : com.bumptech.glide.r.k.i(this.f3577a)) {
            if (!cVar.c() && !cVar.isRunning()) {
                cVar.j();
            }
        }
        this.f3578b.clear();
    }

    public void g(com.bumptech.glide.p.c cVar) {
        this.f3577a.add(cVar);
        if (!this.f3579c) {
            cVar.j();
            return;
        }
        cVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f3578b.add(cVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f3577a.size() + ", isPaused=" + this.f3579c + "}";
    }
}

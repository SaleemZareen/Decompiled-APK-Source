package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements t1, k3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lock f4807f;
    private final Condition g;
    private final Context h;
    private final com.google.android.gms.common.d i;
    private final a1 j;
    final Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> k;
    final Map<com.google.android.gms.common.api.a.c<?>, ConnectionResult> l = new HashMap();
    final com.google.android.gms.common.internal.d m;
    final Map<com.google.android.gms.common.api.a<?>, Boolean> n;
    final com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> o;

    @NotOnlyInitialized
    private volatile y0 p;
    int q;
    final x0 r;
    final r1 s;

    public b1(Context context, x0 x0Var, Lock lock, Looper looper, com.google.android.gms.common.d dVar, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map, com.google.android.gms.common.internal.d dVar2, Map<com.google.android.gms.common.api.a<?>, Boolean> map2, com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a, ArrayList<j3> arrayList, r1 r1Var) {
        this.h = context;
        this.f4807f = lock;
        this.i = dVar;
        this.k = map;
        this.m = dVar2;
        this.n = map2;
        this.o = abstractC0175a;
        this.r = x0Var;
        this.s = r1Var;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a(this);
        }
        this.j = new a1(this, looper);
        this.g = lock.newCondition();
        this.p = new t0(this);
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a() {
        if (this.p instanceof f0) {
            ((f0) this.p).j();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void b() {
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void c() {
        this.p.e();
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void d() {
        if (this.p.g()) {
            this.l.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.k3
    public final void d2(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        this.f4807f.lock();
        try {
            this.p.b(connectionResult, aVar, z);
        } finally {
            this.f4807f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T e(T t) {
        t.o();
        this.p.f(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final boolean f(q qVar) {
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.p);
        for (com.google.android.gms.common.api.a<?> aVar : this.n.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) aVar.d()).println(":");
            com.google.android.gms.common.api.a.f fVar = this.k.get(aVar.b());
            com.google.android.gms.common.internal.p.k(fVar);
            fVar.g(strConcat, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final boolean h() {
        return this.p instanceof f0;
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T i(T t) {
        t.o();
        return (T) this.p.h(t);
    }

    final void l() {
        this.f4807f.lock();
        try {
            this.r.A();
            this.p = new f0(this);
            this.p.d();
            this.g.signalAll();
        } finally {
            this.f4807f.unlock();
        }
    }

    final void m() {
        this.f4807f.lock();
        try {
            this.p = new s0(this, this.m, this.n, this.i, this.o, this.f4807f, this.h);
            this.p.d();
            this.g.signalAll();
        } finally {
            this.f4807f.unlock();
        }
    }

    final void n(ConnectionResult connectionResult) {
        this.f4807f.lock();
        try {
            this.p = new t0(this);
            this.p.d();
            this.g.signalAll();
        } finally {
            this.f4807f.unlock();
        }
    }

    final void o(z0 z0Var) {
        this.j.sendMessage(this.j.obtainMessage(1, z0Var));
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnected(Bundle bundle) {
        this.f4807f.lock();
        try {
            this.p.a(bundle);
        } finally {
            this.f4807f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnectionSuspended(int i) {
        this.f4807f.lock();
        try {
            this.p.c(i);
        } finally {
            this.f4807f.unlock();
        }
    }

    final void p(RuntimeException runtimeException) {
        this.j.sendMessage(this.j.obtainMessage(2, runtimeException));
    }
}

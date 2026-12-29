package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class w implements t1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f4937f;
    private final x0 g;
    private final Looper h;
    private final b1 i;
    private final b1 j;
    private final Map<com.google.android.gms.common.api.a.c<?>, b1> k;
    private final com.google.android.gms.common.api.a.f m;
    private Bundle n;
    private final Lock r;
    private final Set<q> l = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult o = null;
    private ConnectionResult p = null;
    private boolean q = false;
    private int s = 0;

    private w(Context context, x0 x0Var, Lock lock, Looper looper, com.google.android.gms.common.d dVar, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map2, com.google.android.gms.common.internal.d dVar2, com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a, com.google.android.gms.common.api.a.f fVar, ArrayList<j3> arrayList, ArrayList<j3> arrayList2, Map<com.google.android.gms.common.api.a<?>, Boolean> map3, Map<com.google.android.gms.common.api.a<?>, Boolean> map4) {
        this.f4937f = context;
        this.g = x0Var;
        this.r = lock;
        this.h = looper;
        this.m = fVar;
        this.i = new b1(context, x0Var, lock, looper, dVar, map2, null, map4, null, arrayList2, new n3(this, null));
        this.j = new b1(context, x0Var, lock, looper, dVar, map, dVar2, map3, abstractC0175a, arrayList, new p3(this, null));
        a.e.a aVar = new a.e.a();
        Iterator<com.google.android.gms.common.api.a.c<?>> it = map2.keySet().iterator();
        while (it.hasNext()) {
            aVar.put(it.next(), this.i);
        }
        Iterator<com.google.android.gms.common.api.a.c<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            aVar.put(it2.next(), this.j);
        }
        this.k = Collections.unmodifiableMap(aVar);
    }

    private final PendingIntent B() {
        if (this.m == null) {
            return null;
        }
        return b.d.a.c.d.d.e.a(this.f4937f, System.identityHashCode(this.g), this.m.t(), b.d.a.c.d.d.e.f2458a | 134217728);
    }

    private final void j(ConnectionResult connectionResult) {
        int i = this.s;
        if (i == 1) {
            k();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.g.c(connectionResult);
            k();
        }
        this.s = 0;
    }

    private final void k() {
        Iterator<q> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.l.clear();
    }

    private final boolean l() {
        ConnectionResult connectionResult = this.p;
        return connectionResult != null && connectionResult.W1() == 4;
    }

    private final boolean m(d<? extends com.google.android.gms.common.api.h, ? extends com.google.android.gms.common.api.a.b> dVar) {
        b1 b1Var = this.k.get(dVar.u());
        com.google.android.gms.common.internal.p.l(b1Var, "GoogleApiClient is not configured to use the API required for this call.");
        return b1Var.equals(this.j);
    }

    private static boolean n(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.a2();
    }

    public static w p(Context context, x0 x0Var, Lock lock, Looper looper, com.google.android.gms.common.d dVar, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map, com.google.android.gms.common.internal.d dVar2, Map<com.google.android.gms.common.api.a<?>, Boolean> map2, com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a, ArrayList<j3> arrayList) {
        a.e.a aVar = new a.e.a();
        a.e.a aVar2 = new a.e.a();
        com.google.android.gms.common.api.a.f fVar = null;
        for (Map.Entry<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> entry : map.entrySet()) {
            com.google.android.gms.common.api.a.f value = entry.getValue();
            if (true == value.d()) {
                fVar = value;
            }
            if (value.u()) {
                aVar.put(entry.getKey(), value);
            } else {
                aVar2.put(entry.getKey(), value);
            }
        }
        com.google.android.gms.common.internal.p.o(!aVar.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        a.e.a aVar3 = new a.e.a();
        a.e.a aVar4 = new a.e.a();
        for (com.google.android.gms.common.api.a<?> aVar5 : map2.keySet()) {
            com.google.android.gms.common.api.a.c<?> cVarB = aVar5.b();
            if (aVar.containsKey(cVarB)) {
                aVar3.put(aVar5, map2.get(aVar5));
            } else {
                if (!aVar2.containsKey(cVarB)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                aVar4.put(aVar5, map2.get(aVar5));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j3 j3Var = arrayList.get(i);
            if (aVar3.containsKey(j3Var.f4858f)) {
                arrayList2.add(j3Var);
            } else {
                if (!aVar4.containsKey(j3Var.f4858f)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(j3Var);
            }
        }
        return new w(context, x0Var, lock, looper, dVar, aVar, aVar2, dVar2, abstractC0175a, fVar, arrayList2, arrayList3, aVar3, aVar4);
    }

    static /* bridge */ /* synthetic */ void w(w wVar, int i, boolean z) {
        wVar.g.b(i, z);
        wVar.p = null;
        wVar.o = null;
    }

    static /* bridge */ /* synthetic */ void x(w wVar, Bundle bundle) {
        Bundle bundle2 = wVar.n;
        if (bundle2 == null) {
            wVar.n = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    static /* bridge */ /* synthetic */ void y(w wVar) {
        ConnectionResult connectionResult;
        if (!n(wVar.o)) {
            if (wVar.o != null && n(wVar.p)) {
                wVar.j.d();
                ConnectionResult connectionResult2 = wVar.o;
                com.google.android.gms.common.internal.p.k(connectionResult2);
                wVar.j(connectionResult2);
                return;
            }
            ConnectionResult connectionResult3 = wVar.o;
            if (connectionResult3 == null || (connectionResult = wVar.p) == null) {
                return;
            }
            if (wVar.j.q < wVar.i.q) {
                connectionResult3 = connectionResult;
            }
            wVar.j(connectionResult3);
            return;
        }
        if (!n(wVar.p) && !wVar.l()) {
            ConnectionResult connectionResult4 = wVar.p;
            if (connectionResult4 != null) {
                if (wVar.s == 1) {
                    wVar.k();
                    return;
                } else {
                    wVar.j(connectionResult4);
                    wVar.i.d();
                    return;
                }
            }
            return;
        }
        int i = wVar.s;
        if (i == 1) {
            wVar.k();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
        } else {
            x0 x0Var = wVar.g;
            com.google.android.gms.common.internal.p.k(x0Var);
            x0Var.a(wVar.n);
            wVar.k();
        }
        wVar.s = 0;
    }

    public final boolean A() {
        this.r.lock();
        try {
            return this.s == 2;
        } finally {
            this.r.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a() {
        this.i.a();
        this.j.a();
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void b() {
        this.r.lock();
        try {
            boolean zA = A();
            this.j.d();
            this.p = new ConnectionResult(4);
            if (zA) {
                new b.d.a.c.d.d.j(this.h).post(new l3(this));
            } else {
                k();
            }
        } finally {
            this.r.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void c() {
        this.s = 2;
        this.q = false;
        this.p = null;
        this.o = null;
        this.i.c();
        this.j.c();
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void d() {
        this.p = null;
        this.o = null;
        this.s = 0;
        this.i.d();
        this.j.d();
        k();
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T e(T t) {
        if (!m(t)) {
            this.i.e(t);
            return t;
        }
        if (l()) {
            t.y(new Status(4, (String) null, B()));
            return t;
        }
        this.j.e(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final boolean f(q qVar) {
        this.r.lock();
        try {
            if ((!A() && !h()) || this.j.h()) {
                return false;
            }
            this.l.add(qVar);
            if (this.s == 0) {
                this.s = 1;
            }
            this.p = null;
            this.j.c();
            return true;
        } finally {
            this.r.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.j.g(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.i.g(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final boolean h() {
        this.r.lock();
        try {
            boolean z = false;
            if (this.i.h() && (this.j.h() || l() || this.s == 1)) {
                z = true;
            }
            return z;
        } finally {
            this.r.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T i(T t) {
        if (!m(t)) {
            return (T) this.i.i(t);
        }
        if (!l()) {
            return (T) this.j.i(t);
        }
        t.y(new Status(4, (String) null, B()));
        return t;
    }
}

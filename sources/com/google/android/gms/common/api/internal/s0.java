package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b1 f4906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f4907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f4908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.d f4909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConnectionResult f4910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4911f;
    private int h;
    private b.d.a.c.e.f k;
    private boolean l;
    private boolean m;
    private boolean n;
    private com.google.android.gms.common.internal.i o;
    private boolean p;
    private boolean q;
    private final com.google.android.gms.common.internal.d r;
    private final Map<com.google.android.gms.common.api.a<?>, Boolean> s;
    private final com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> t;
    private int g = 0;
    private final Bundle i = new Bundle();
    private final Set<com.google.android.gms.common.api.a.c> j = new HashSet();
    private final ArrayList<Future<?>> u = new ArrayList<>();

    public s0(b1 b1Var, com.google.android.gms.common.internal.d dVar, Map<com.google.android.gms.common.api.a<?>, Boolean> map, com.google.android.gms.common.d dVar2, com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a, Lock lock, Context context) {
        this.f4906a = b1Var;
        this.r = dVar;
        this.s = map;
        this.f4909d = dVar2;
        this.t = abstractC0175a;
        this.f4907b = lock;
        this.f4908c = context;
    }

    static /* bridge */ /* synthetic */ void B(s0 s0Var, zak zakVar) {
        if (s0Var.o(0)) {
            ConnectionResult connectionResultW1 = zakVar.W1();
            if (!connectionResultW1.a2()) {
                if (!s0Var.q(connectionResultW1)) {
                    s0Var.l(connectionResultW1);
                    return;
                } else {
                    s0Var.i();
                    s0Var.n();
                    return;
                }
            }
            zav zavVarX1 = zakVar.X1();
            com.google.android.gms.common.internal.p.k(zavVarX1);
            zav zavVar = zavVarX1;
            ConnectionResult connectionResultW2 = zavVar.W1();
            if (!connectionResultW2.a2()) {
                String strValueOf = String.valueOf(connectionResultW2);
                String.valueOf(strValueOf).length();
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(strValueOf)), new Exception());
                s0Var.l(connectionResultW2);
                return;
            }
            s0Var.n = true;
            com.google.android.gms.common.internal.i iVarX1 = zavVar.X1();
            com.google.android.gms.common.internal.p.k(iVarX1);
            s0Var.o = iVarX1;
            s0Var.p = zavVar.Y1();
            s0Var.q = zavVar.Z1();
            s0Var.n();
        }
    }

    private final void J() {
        ArrayList<Future<?>> arrayList = this.u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).cancel(true);
        }
        this.u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        this.m = false;
        this.f4906a.r.p = Collections.emptySet();
        for (com.google.android.gms.common.api.a.c<?> cVar : this.j) {
            if (!this.f4906a.l.containsKey(cVar)) {
                this.f4906a.l.put(cVar, new ConnectionResult(17, null));
            }
        }
    }

    private final void j(boolean z) {
        b.d.a.c.e.f fVar = this.k;
        if (fVar != null) {
            if (fVar.a() && z) {
                fVar.b();
            }
            fVar.s();
            com.google.android.gms.common.internal.p.k(this.r);
            this.o = null;
        }
    }

    private final void k() {
        this.f4906a.l();
        c1.a().execute(new g0(this));
        b.d.a.c.e.f fVar = this.k;
        if (fVar != null) {
            if (this.p) {
                com.google.android.gms.common.internal.i iVar = this.o;
                com.google.android.gms.common.internal.p.k(iVar);
                fVar.p(iVar, this.q);
            }
            j(false);
        }
        Iterator<com.google.android.gms.common.api.a.c<?>> it = this.f4906a.l.keySet().iterator();
        while (it.hasNext()) {
            com.google.android.gms.common.api.a.f fVar2 = this.f4906a.k.get(it.next());
            com.google.android.gms.common.internal.p.k(fVar2);
            fVar2.s();
        }
        this.f4906a.s.a(this.i.isEmpty() ? null : this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult) {
        J();
        j(!connectionResult.Z1());
        this.f4906a.n(connectionResult);
        this.f4906a.s.c(connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        int iB = aVar.c().b();
        if ((!z || connectionResult.Z1() || this.f4909d.c(connectionResult.W1()) != null) && (this.f4910e == null || iB < this.f4911f)) {
            this.f4910e = connectionResult;
            this.f4911f = iB;
        }
        this.f4906a.l.put(aVar.b(), connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.h != 0) {
            return;
        }
        if (!this.m || this.n) {
            ArrayList arrayList = new ArrayList();
            this.g = 1;
            this.h = this.f4906a.k.size();
            for (com.google.android.gms.common.api.a.c<?> cVar : this.f4906a.k.keySet()) {
                if (!this.f4906a.l.containsKey(cVar)) {
                    arrayList.add(this.f4906a.k.get(cVar));
                } else if (p()) {
                    k();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.u.add(c1.a().submit(new l0(this, arrayList)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(int i) {
        if (this.g == i) {
            return true;
        }
        Log.w("GACConnecting", this.f4906a.r.w());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i2 = this.h;
        StringBuilder sb = new StringBuilder(33);
        sb.append("mRemainingConnections=");
        sb.append(i2);
        Log.w("GACConnecting", sb.toString());
        String strR = r(this.g);
        String strR2 = r(i);
        StringBuilder sb2 = new StringBuilder(strR.length() + 70 + strR2.length());
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(strR);
        sb2.append(" but received callback for step ");
        sb2.append(strR2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        l(new ConnectionResult(8, null));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p() {
        int i = this.h - 1;
        this.h = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GACConnecting", this.f4906a.r.w());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            l(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.f4910e;
        if (connectionResult == null) {
            return true;
        }
        this.f4906a.q = this.f4911f;
        l(connectionResult);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(ConnectionResult connectionResult) {
        return this.l && !connectionResult.Z1();
    }

    private static final String r(int i) {
        return i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    static /* bridge */ /* synthetic */ Set y(s0 s0Var) {
        com.google.android.gms.common.internal.d dVar = s0Var.r;
        if (dVar == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(dVar.g());
        Map<com.google.android.gms.common.api.a<?>, com.google.android.gms.common.internal.a0> mapK = s0Var.r.k();
        for (com.google.android.gms.common.api.a<?> aVar : mapK.keySet()) {
            if (!s0Var.f4906a.l.containsKey(aVar.b())) {
                hashSet.addAll(mapK.get(aVar).f4998a);
            }
        }
        return hashSet;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Bundle bundle) {
        if (o(1)) {
            if (bundle != null) {
                this.i.putAll(bundle);
            }
            if (p()) {
                k();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        if (o(1)) {
            m(connectionResult, aVar, z);
            if (p()) {
                k();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(int i) {
        l(new ConnectionResult(8, null));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [b.d.a.c.e.f, com.google.android.gms.common.api.a$f] */
    @Override // com.google.android.gms.common.api.internal.y0
    public final void d() {
        this.f4906a.l.clear();
        this.m = false;
        o0 o0Var = null;
        this.f4910e = null;
        this.g = 0;
        this.l = true;
        this.n = false;
        this.p = false;
        HashMap map = new HashMap();
        boolean z = false;
        for (com.google.android.gms.common.api.a<?> aVar : this.s.keySet()) {
            com.google.android.gms.common.api.a.f fVar = this.f4906a.k.get(aVar.b());
            com.google.android.gms.common.internal.p.k(fVar);
            com.google.android.gms.common.api.a.f fVar2 = fVar;
            z |= aVar.c().b() == 1;
            boolean zBooleanValue = this.s.get(aVar).booleanValue();
            if (fVar2.u()) {
                this.m = true;
                if (zBooleanValue) {
                    this.j.add(aVar.b());
                } else {
                    this.l = false;
                }
            }
            map.put(fVar2, new h0(this, aVar, zBooleanValue));
        }
        if (z) {
            this.m = false;
        }
        if (this.m) {
            com.google.android.gms.common.internal.p.k(this.r);
            com.google.android.gms.common.internal.p.k(this.t);
            this.r.l(Integer.valueOf(System.identityHashCode(this.f4906a.r)));
            p0 p0Var = new p0(this, o0Var);
            com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a = this.t;
            Context context = this.f4908c;
            Looper looperL = this.f4906a.r.l();
            com.google.android.gms.common.internal.d dVar = this.r;
            this.k = abstractC0175a.c(context, looperL, dVar, dVar.h(), p0Var, p0Var);
        }
        this.h = this.f4906a.k.size();
        this.u.add(c1.a().submit(new k0(this, map)));
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void e() {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T f(T t) {
        this.f4906a.r.h.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final boolean g() {
        J();
        j(true);
        this.f4906a.n(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T h(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}

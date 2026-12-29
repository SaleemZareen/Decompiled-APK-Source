package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j1<O extends com.google.android.gms.common.api.a.d> implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c, k3 {

    @NotOnlyInitialized
    private final com.google.android.gms.common.api.a.f g;
    private final b<O> h;
    private final z i;
    private final int l;
    private final k2 m;
    private boolean n;
    final /* synthetic */ g r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Queue<y2> f4857f = new LinkedList();
    private final Set<b3> j = new HashSet();
    private final Map<j.a<?>, a2> k = new HashMap();
    private final List<l1> o = new ArrayList();
    private ConnectionResult p = null;
    private int q = 0;

    public j1(g gVar, com.google.android.gms.common.api.c<O> cVar) {
        this.r = gVar;
        com.google.android.gms.common.api.a.f fVarU = cVar.u(gVar.p.getLooper(), this);
        this.g = fVarU;
        this.h = cVar.o();
        this.i = new z();
        this.l = cVar.t();
        if (fVarU.u()) {
            this.m = cVar.v(gVar.g, gVar.p);
        } else {
            this.m = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Feature b(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] featureArrN = this.g.n();
            if (featureArrN == null) {
                featureArrN = new Feature[0];
            }
            a.e.a aVar = new a.e.a(featureArrN.length);
            for (Feature feature : featureArrN) {
                aVar.put(feature.W1(), Long.valueOf(feature.X1()));
            }
            for (Feature feature2 : featureArr) {
                Long l = (Long) aVar.get(feature2.W1());
                if (l == null || l.longValue() < feature2.X1()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    private final void c(ConnectionResult connectionResult) {
        Iterator<b3> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().b(this.h, connectionResult, com.google.android.gms.common.internal.n.b(connectionResult, ConnectionResult.j) ? this.g.o() : null);
        }
        this.j.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Status status) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        e(status, null, false);
    }

    private final void e(Status status, Exception exc, boolean z) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator<y2> it = this.f4857f.iterator();
        while (it.hasNext()) {
            y2 next = it.next();
            if (!z || next.f4958a == 2) {
                if (status != null) {
                    next.a(status);
                } else {
                    next.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void f() {
        ArrayList arrayList = new ArrayList(this.f4857f);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            y2 y2Var = (y2) arrayList.get(i);
            if (!this.g.a()) {
                return;
            }
            if (l(y2Var)) {
                this.f4857f.remove(y2Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        A();
        c(ConnectionResult.j);
        k();
        Iterator<a2> it = this.k.values().iterator();
        while (it.hasNext()) {
            a2 next = it.next();
            if (b(next.f4798a.c()) != null) {
                it.remove();
            } else {
                try {
                    next.f4798a.d(this.g, new com.google.android.gms.tasks.k<>());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.g.h("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        f();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(int i) {
        A();
        this.n = true;
        this.i.e(i, this.g.q());
        g gVar = this.r;
        gVar.p.sendMessageDelayed(Message.obtain(gVar.p, 9, this.h), this.r.f4831a);
        g gVar2 = this.r;
        gVar2.p.sendMessageDelayed(Message.obtain(gVar2.p, 11, this.h), this.r.f4832b);
        this.r.i.c();
        Iterator<a2> it = this.k.values().iterator();
        while (it.hasNext()) {
            it.next().f4800c.run();
        }
    }

    private final void i() {
        this.r.p.removeMessages(12, this.h);
        g gVar = this.r;
        gVar.p.sendMessageDelayed(gVar.p.obtainMessage(12, this.h), this.r.f4833c);
    }

    private final void j(y2 y2Var) {
        y2Var.d(this.i, M());
        try {
            y2Var.c(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.g.h("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void k() {
        if (this.n) {
            this.r.p.removeMessages(11, this.h);
            this.r.p.removeMessages(9, this.h);
            this.n = false;
        }
    }

    private final boolean l(y2 y2Var) {
        if (!(y2Var instanceof s1)) {
            j(y2Var);
            return true;
        }
        s1 s1Var = (s1) y2Var;
        Feature featureB = b(s1Var.g(this));
        if (featureB == null) {
            j(y2Var);
            return true;
        }
        String name = this.g.getClass().getName();
        String strW1 = featureB.W1();
        long jX1 = featureB.X1();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 77 + String.valueOf(strW1).length());
        sb.append(name);
        sb.append(" could not execute call because it requires feature (");
        sb.append(strW1);
        sb.append(", ");
        sb.append(jX1);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        if (!this.r.q || !s1Var.f(this)) {
            s1Var.b(new UnsupportedApiCallException(featureB));
            return true;
        }
        l1 l1Var = new l1(this.h, featureB, null);
        int iIndexOf = this.o.indexOf(l1Var);
        if (iIndexOf >= 0) {
            l1 l1Var2 = this.o.get(iIndexOf);
            this.r.p.removeMessages(15, l1Var2);
            g gVar = this.r;
            gVar.p.sendMessageDelayed(Message.obtain(gVar.p, 15, l1Var2), this.r.f4831a);
            return false;
        }
        this.o.add(l1Var);
        g gVar2 = this.r;
        gVar2.p.sendMessageDelayed(Message.obtain(gVar2.p, 15, l1Var), this.r.f4831a);
        g gVar3 = this.r;
        gVar3.p.sendMessageDelayed(Message.obtain(gVar3.p, 16, l1Var), this.r.f4832b);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (m(connectionResult)) {
            return false;
        }
        this.r.h(connectionResult, this.l);
        return false;
    }

    private final boolean m(ConnectionResult connectionResult) {
        synchronized (g.t) {
            g gVar = this.r;
            if (gVar.m == null || !gVar.n.contains(this.h)) {
                return false;
            }
            this.r.m.s(connectionResult, this.l);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n(boolean z) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        if (!this.g.a() || this.k.size() != 0) {
            return false;
        }
        if (!this.i.g()) {
            this.g.h("Timing out service connection.");
            return true;
        }
        if (z) {
            i();
        }
        return false;
    }

    static /* bridge */ /* synthetic */ void y(j1 j1Var, l1 l1Var) {
        if (j1Var.o.contains(l1Var) && !j1Var.n) {
            if (j1Var.g.a()) {
                j1Var.f();
            } else {
                j1Var.B();
            }
        }
    }

    static /* bridge */ /* synthetic */ void z(j1 j1Var, l1 l1Var) {
        Feature[] featureArrG;
        if (j1Var.o.remove(l1Var)) {
            j1Var.r.p.removeMessages(15, l1Var);
            j1Var.r.p.removeMessages(16, l1Var);
            Feature feature = l1Var.f4868b;
            ArrayList arrayList = new ArrayList(j1Var.f4857f.size());
            for (y2 y2Var : j1Var.f4857f) {
                if ((y2Var instanceof s1) && (featureArrG = ((s1) y2Var).g(j1Var)) != null && com.google.android.gms.common.util.b.c(featureArrG, feature)) {
                    arrayList.add(y2Var);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                y2 y2Var2 = (y2) arrayList.get(i);
                j1Var.f4857f.remove(y2Var2);
                y2Var2.b(new UnsupportedApiCallException(feature));
            }
        }
    }

    public final void A() {
        com.google.android.gms.common.internal.p.d(this.r.p);
        this.p = null;
    }

    public final void B() {
        com.google.android.gms.common.internal.p.d(this.r.p);
        if (this.g.a() || this.g.l()) {
            return;
        }
        try {
            g gVar = this.r;
            int iB = gVar.i.b(gVar.g, this.g);
            if (iB != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iB, null);
                String name = this.g.getClass().getName();
                String string = connectionResult.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                E(connectionResult, null);
                return;
            }
            g gVar2 = this.r;
            com.google.android.gms.common.api.a.f fVar = this.g;
            n1 n1Var = new n1(gVar2, fVar, this.h);
            if (fVar.u()) {
                k2 k2Var = this.m;
                com.google.android.gms.common.internal.p.k(k2Var);
                k2Var.B2(n1Var);
            }
            try {
                this.g.r(n1Var);
            } catch (SecurityException e2) {
                E(new ConnectionResult(10), e2);
            }
        } catch (IllegalStateException e3) {
            E(new ConnectionResult(10), e3);
        }
    }

    public final void C(y2 y2Var) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        if (this.g.a()) {
            if (l(y2Var)) {
                i();
                return;
            } else {
                this.f4857f.add(y2Var);
                return;
            }
        }
        this.f4857f.add(y2Var);
        ConnectionResult connectionResult = this.p;
        if (connectionResult == null || !connectionResult.Z1()) {
            B();
        } else {
            E(this.p, null);
        }
    }

    final void D() {
        this.q++;
    }

    public final void E(ConnectionResult connectionResult, Exception exc) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        k2 k2Var = this.m;
        if (k2Var != null) {
            k2Var.C2();
        }
        A();
        this.r.i.c();
        c(connectionResult);
        if ((this.g instanceof com.google.android.gms.common.internal.v.e) && connectionResult.W1() != 24) {
            this.r.f4834d = true;
            g gVar = this.r;
            gVar.p.sendMessageDelayed(gVar.p.obtainMessage(19), 300000L);
        }
        if (connectionResult.W1() == 4) {
            d(g.s);
            return;
        }
        if (this.f4857f.isEmpty()) {
            this.p = connectionResult;
            return;
        }
        if (exc != null) {
            com.google.android.gms.common.internal.p.d(this.r.p);
            e(null, exc, false);
            return;
        }
        if (!this.r.q) {
            d(g.i(this.h, connectionResult));
            return;
        }
        e(g.i(this.h, connectionResult), null, true);
        if (this.f4857f.isEmpty() || m(connectionResult) || this.r.h(connectionResult, this.l)) {
            return;
        }
        if (connectionResult.W1() == 18) {
            this.n = true;
        }
        if (!this.n) {
            d(g.i(this.h, connectionResult));
        } else {
            g gVar2 = this.r;
            gVar2.p.sendMessageDelayed(Message.obtain(gVar2.p, 9, this.h), this.r.f4831a);
        }
    }

    public final void F(ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        com.google.android.gms.common.api.a.f fVar = this.g;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 25 + String.valueOf(strValueOf).length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(strValueOf);
        fVar.h(sb.toString());
        E(connectionResult, null);
    }

    public final void G(b3 b3Var) {
        com.google.android.gms.common.internal.p.d(this.r.p);
        this.j.add(b3Var);
    }

    public final void H() {
        com.google.android.gms.common.internal.p.d(this.r.p);
        if (this.n) {
            B();
        }
    }

    public final void I() {
        com.google.android.gms.common.internal.p.d(this.r.p);
        d(g.r);
        this.i.f();
        for (j.a aVar : (j.a[]) this.k.keySet().toArray(new j.a[0])) {
            C(new x2(aVar, new com.google.android.gms.tasks.k()));
        }
        c(new ConnectionResult(4));
        if (this.g.a()) {
            this.g.c(new i1(this));
        }
    }

    public final void J() {
        com.google.android.gms.common.internal.p.d(this.r.p);
        if (this.n) {
            k();
            g gVar = this.r;
            d(gVar.h.i(gVar.g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.g.h("Timing out connection while resuming.");
        }
    }

    final boolean L() {
        return this.g.a();
    }

    public final boolean M() {
        return this.g.u();
    }

    public final boolean a() {
        return n(true);
    }

    @Override // com.google.android.gms.common.api.internal.k3
    public final void d2(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        throw null;
    }

    public final int o() {
        return this.l;
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnected(Bundle bundle) {
        if (Looper.myLooper() == this.r.p.getLooper()) {
            g();
        } else {
            this.r.p.post(new f1(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        E(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnectionSuspended(int i) {
        if (Looper.myLooper() == this.r.p.getLooper()) {
            h(i);
        } else {
            this.r.p.post(new g1(this, i));
        }
    }

    final int p() {
        return this.q;
    }

    public final ConnectionResult q() {
        com.google.android.gms.common.internal.p.d(this.r.p);
        return this.p;
    }

    public final com.google.android.gms.common.api.a.f s() {
        return this.g;
    }

    public final Map<j.a<?>, a2> u() {
        return this.k;
    }
}

package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends com.google.android.gms.common.api.d implements r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f4948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.internal.i0 f4949c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f4952f;
    private final Looper g;
    private volatile boolean i;
    private long j;
    private long k;
    private final v0 l;
    private final com.google.android.gms.common.c m;
    q1 n;
    final Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> o;
    Set<Scope> p;
    final com.google.android.gms.common.internal.d q;
    final Map<com.google.android.gms.common.api.a<?>, Boolean> r;
    final com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> s;
    private final k t;
    private final ArrayList<j3> u;
    private Integer v;
    Set<r2> w;
    final t2 x;
    private final com.google.android.gms.common.internal.h0 y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t1 f4950d = null;
    final Queue<d<?, ?>> h = new LinkedList();

    public x0(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.d dVar, com.google.android.gms.common.c cVar, com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a, Map<com.google.android.gms.common.api.a<?>, Boolean> map, List<com.google.android.gms.common.api.d.b> list, List<com.google.android.gms.common.api.d.c> list2, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map2, int i, int i2, ArrayList<j3> arrayList) {
        this.j = true != com.google.android.gms.common.util.e.a() ? 120000L : 10000L;
        this.k = 5000L;
        this.p = new HashSet();
        this.t = new k();
        this.v = null;
        this.w = null;
        u0 u0Var = new u0(this);
        this.y = u0Var;
        this.f4952f = context;
        this.f4948b = lock;
        this.f4949c = new com.google.android.gms.common.internal.i0(looper, u0Var);
        this.g = looper;
        this.l = new v0(this, looper);
        this.m = cVar;
        this.f4951e = i;
        if (i >= 0) {
            this.v = Integer.valueOf(i2);
        }
        this.r = map;
        this.o = map2;
        this.u = arrayList;
        this.x = new t2();
        Iterator<com.google.android.gms.common.api.d.b> it = list.iterator();
        while (it.hasNext()) {
            this.f4949c.f(it.next());
        }
        Iterator<com.google.android.gms.common.api.d.c> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.f4949c.g(it2.next());
        }
        this.q = dVar;
        this.s = abstractC0175a;
    }

    private final void B(int i) {
        Integer num = this.v;
        if (num == null) {
            this.v = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String strX = x(i);
            String strX2 = x(this.v.intValue());
            StringBuilder sb = new StringBuilder(strX.length() + 51 + strX2.length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(strX);
            sb.append(". Mode was already set to ");
            sb.append(strX2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.f4950d != null) {
            return;
        }
        boolean zU = false;
        boolean zD = false;
        for (com.google.android.gms.common.api.a.f fVar : this.o.values()) {
            zU |= fVar.u();
            zD |= fVar.d();
        }
        int iIntValue = this.v.intValue();
        if (iIntValue == 1) {
            if (!zU) {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }
            if (zD) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        } else if (iIntValue == 2 && zU) {
            this.f4950d = w.p(this.f4952f, this, this.f4948b, this.g, this.m, this.o, this.q, this.r, this.s, this.u);
            return;
        }
        this.f4950d = new b1(this.f4952f, this, this.f4948b, this.g, this.m, this.o, this.q, this.r, this.s, this.u, this);
    }

    private final void C() {
        this.f4949c.b();
        t1 t1Var = this.f4950d;
        com.google.android.gms.common.internal.p.k(t1Var);
        t1Var.c();
    }

    public static int v(Iterable<com.google.android.gms.common.api.a.f> iterable, boolean z) {
        boolean zU = false;
        boolean zD = false;
        for (com.google.android.gms.common.api.a.f fVar : iterable) {
            zU |= fVar.u();
            zD |= fVar.d();
        }
        if (zU) {
            return (zD && z) ? 2 : 1;
        }
        return 3;
    }

    static String x(int i) {
        if (i == 1) {
            return "SIGN_IN_MODE_REQUIRED";
        }
        if (i != 2) {
            return i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
        }
        return "SIGN_IN_MODE_OPTIONAL";
    }

    static /* bridge */ /* synthetic */ void y(x0 x0Var) {
        x0Var.f4948b.lock();
        try {
            if (x0Var.i) {
                x0Var.C();
            }
        } finally {
            x0Var.f4948b.unlock();
        }
    }

    static /* bridge */ /* synthetic */ void z(x0 x0Var) {
        x0Var.f4948b.lock();
        try {
            if (x0Var.A()) {
                x0Var.C();
            }
        } finally {
            x0Var.f4948b.unlock();
        }
    }

    final boolean A() {
        if (!this.i) {
            return false;
        }
        this.i = false;
        this.l.removeMessages(2);
        this.l.removeMessages(1);
        q1 q1Var = this.n;
        if (q1Var != null) {
            q1Var.b();
            this.n = null;
        }
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void a(Bundle bundle) {
        while (!this.h.isEmpty()) {
            h(this.h.remove());
        }
        this.f4949c.d(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void b(int i, boolean z) {
        if (i == 1) {
            if (!z && !this.i) {
                this.i = true;
                if (this.n == null && !com.google.android.gms.common.util.e.a()) {
                    try {
                        this.n = this.m.v(this.f4952f.getApplicationContext(), new w0(this));
                    } catch (SecurityException unused) {
                    }
                }
                v0 v0Var = this.l;
                v0Var.sendMessageDelayed(v0Var.obtainMessage(1), this.j);
                v0 v0Var2 = this.l;
                v0Var2.sendMessageDelayed(v0Var2.obtainMessage(2), this.k);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.x.f4923a.toArray(new BasePendingResult[0])) {
            basePendingResult.g(t2.f4922c);
        }
        this.f4949c.e(i);
        this.f4949c.a();
        if (i == 2) {
            C();
        }
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void c(ConnectionResult connectionResult) {
        if (!this.m.k(this.f4952f, connectionResult.W1())) {
            A();
        }
        if (this.i) {
            return;
        }
        this.f4949c.c(connectionResult);
        this.f4949c.a();
    }

    @Override // com.google.android.gms.common.api.d
    public final void d() {
        this.f4948b.lock();
        try {
            int i = 2;
            boolean z = false;
            if (this.f4951e >= 0) {
                com.google.android.gms.common.internal.p.o(this.v != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.v;
                if (num == null) {
                    this.v = Integer.valueOf(v(this.o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            Integer num2 = this.v;
            com.google.android.gms.common.internal.p.k(num2);
            int iIntValue = num2.intValue();
            this.f4948b.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i = iIntValue;
                    }
                    StringBuilder sb = new StringBuilder(33);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i);
                    com.google.android.gms.common.internal.p.b(z, sb.toString());
                    B(i);
                    C();
                    this.f4948b.unlock();
                    return;
                }
                i = iIntValue;
                StringBuilder sb2 = new StringBuilder(33);
                sb2.append("Illegal sign-in mode: ");
                sb2.append(i);
                com.google.android.gms.common.internal.p.b(z, sb2.toString());
                B(i);
                C();
                this.f4948b.unlock();
                return;
            } finally {
                this.f4948b.unlock();
            }
            z = true;
        } catch (Throwable th) {
            this.f4948b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void e() {
        Lock lock;
        this.f4948b.lock();
        try {
            this.x.b();
            t1 t1Var = this.f4950d;
            if (t1Var != null) {
                t1Var.d();
            }
            this.t.d();
            for (d<?, ?> dVar : this.h) {
                dVar.r(null);
                dVar.e();
            }
            this.h.clear();
            if (this.f4950d == null) {
                lock = this.f4948b;
            } else {
                A();
                this.f4949c.a();
                lock = this.f4948b;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.f4948b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f4952f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.i);
        printWriter.append(" mWorkQueue.size()=").print(this.h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.x.f4923a.size());
        t1 t1Var = this.f4950d;
        if (t1Var != null) {
            t1Var.g(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T g(T t) {
        Lock lock;
        com.google.android.gms.common.api.a<?> aVarT = t.t();
        boolean zContainsKey = this.o.containsKey(t.u());
        String strD = aVarT != null ? aVarT.d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(strD);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.p.b(zContainsKey, sb.toString());
        this.f4948b.lock();
        try {
            t1 t1Var = this.f4950d;
            if (t1Var == null) {
                this.h.add(t);
                lock = this.f4948b;
            } else {
                t = (T) t1Var.e(t);
                lock = this.f4948b;
            }
            lock.unlock();
            return t;
        } catch (Throwable th) {
            this.f4948b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T h(T t) {
        Lock lock;
        com.google.android.gms.common.api.a<?> aVarT = t.t();
        boolean zContainsKey = this.o.containsKey(t.u());
        String strD = aVarT != null ? aVarT.d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(strD);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.p.b(zContainsKey, sb.toString());
        this.f4948b.lock();
        try {
            t1 t1Var = this.f4950d;
            if (t1Var == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (this.i) {
                this.h.add(t);
                while (!this.h.isEmpty()) {
                    d<?, ?> dVarRemove = this.h.remove();
                    this.x.a(dVarRemove);
                    dVarRemove.y(Status.m);
                }
                lock = this.f4948b;
            } else {
                t = (T) t1Var.i(t);
                lock = this.f4948b;
            }
            lock.unlock();
            return t;
        } catch (Throwable th) {
            this.f4948b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final <C extends com.google.android.gms.common.api.a.f> C j(com.google.android.gms.common.api.a.c<C> cVar) {
        C c2 = (C) this.o.get(cVar);
        com.google.android.gms.common.internal.p.l(c2, "Appropriate Api was not requested.");
        return c2;
    }

    @Override // com.google.android.gms.common.api.d
    public final Context k() {
        return this.f4952f;
    }

    @Override // com.google.android.gms.common.api.d
    public final Looper l() {
        return this.g;
    }

    @Override // com.google.android.gms.common.api.d
    public final boolean m() {
        t1 t1Var = this.f4950d;
        return t1Var != null && t1Var.h();
    }

    @Override // com.google.android.gms.common.api.d
    public final boolean n(q qVar) {
        t1 t1Var = this.f4950d;
        return t1Var != null && t1Var.f(qVar);
    }

    @Override // com.google.android.gms.common.api.d
    public final void o() {
        t1 t1Var = this.f4950d;
        if (t1Var != null) {
            t1Var.b();
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void p(com.google.android.gms.common.api.d.c cVar) {
        this.f4949c.g(cVar);
    }

    @Override // com.google.android.gms.common.api.d
    public final <L> j<L> q(L l) {
        this.f4948b.lock();
        try {
            return this.t.c(l, this.g, "NO_TYPE");
        } finally {
            this.f4948b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void r(androidx.fragment.app.c cVar) {
        h hVar = new h(cVar);
        if (this.f4951e < 0) {
            throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
        }
        a3.t(hVar).v(this.f4951e);
    }

    @Override // com.google.android.gms.common.api.d
    public final void s(com.google.android.gms.common.api.d.c cVar) {
        this.f4949c.h(cVar);
    }

    @Override // com.google.android.gms.common.api.d
    public final void t(r2 r2Var) {
        this.f4948b.lock();
        try {
            Set<r2> set = this.w;
            if (set == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (set.remove(r2Var)) {
                this.f4948b.lock();
                try {
                    Set<r2> set2 = this.w;
                    if (set2 == null) {
                        this.f4948b.unlock();
                    } else {
                        boolean z = !set2.isEmpty();
                        this.f4948b.unlock();
                        if (!z) {
                        }
                    }
                    t1 t1Var = this.f4950d;
                    if (t1Var != null) {
                        t1Var.a();
                    }
                } finally {
                    this.f4948b.unlock();
                }
            } else {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            }
        } catch (Throwable th) {
            this.f4948b.unlock();
            throw th;
        }
    }

    final String w() {
        StringWriter stringWriter = new StringWriter();
        f(BuildConfig.FLAVOR, null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }
}

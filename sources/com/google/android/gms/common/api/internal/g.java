package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class g implements Handler.Callback {
    public static final Status r = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status s = new Status(4, "The user must be signed in to make this API call.");
    private static final Object t = new Object();
    private static g u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TelemetryData f4835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.gms.common.internal.t f4836f;
    private final Context g;
    private final com.google.android.gms.common.c h;
    private final com.google.android.gms.common.internal.j0 i;

    @NotOnlyInitialized
    private final Handler p;
    private volatile boolean q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4831a = 5000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4832b = 120000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4833c = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4834d = false;
    private final AtomicInteger j = new AtomicInteger(1);
    private final AtomicInteger k = new AtomicInteger(0);
    private final Map<b<?>, j1<?>> l = new ConcurrentHashMap(5, 0.75f, 1);
    private a0 m = null;
    private final Set<b<?>> n = new a.e.b();
    private final Set<b<?>> o = new a.e.b();

    private g(Context context, Looper looper, com.google.android.gms.common.c cVar) {
        this.q = true;
        this.g = context;
        b.d.a.c.d.d.j jVar = new b.d.a.c.d.d.j(looper, this);
        this.p = jVar;
        this.h = cVar;
        this.i = new com.google.android.gms.common.internal.j0(cVar);
        if (com.google.android.gms.common.util.j.a(context)) {
            this.q = false;
        }
        jVar.sendMessage(jVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (t) {
            g gVar = u;
            if (gVar != null) {
                gVar.k.incrementAndGet();
                Handler handler = gVar.p;
                handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status i(b<?> bVar, ConnectionResult connectionResult) {
        String strB = bVar.b();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 63 + String.valueOf(strValueOf).length());
        sb.append("API: ");
        sb.append(strB);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(strValueOf);
        return new Status(connectionResult, sb.toString());
    }

    private final j1<?> j(com.google.android.gms.common.api.c<?> cVar) {
        Object objO = cVar.o();
        j1<?> j1Var = this.l.get(objO);
        if (j1Var == null) {
            j1Var = new j1<>(this, cVar);
            this.l.put((b<?>) objO, j1Var);
        }
        if (j1Var.M()) {
            this.o.add((b<?>) objO);
        }
        j1Var.B();
        return j1Var;
    }

    private final com.google.android.gms.common.internal.t k() {
        if (this.f4836f == null) {
            this.f4836f = com.google.android.gms.common.internal.s.a(this.g);
        }
        return this.f4836f;
    }

    private final void l() {
        TelemetryData telemetryData = this.f4835e;
        if (telemetryData != null) {
            if (telemetryData.W1() > 0 || g()) {
                k().b(telemetryData);
            }
            this.f4835e = null;
        }
    }

    private final <T> void m(com.google.android.gms.tasks.k<T> kVar, int i, com.google.android.gms.common.api.c cVar) {
        v1 v1VarA;
        if (i == 0 || (v1VarA = v1.a(this, i, cVar.o())) == null) {
            return;
        }
        com.google.android.gms.tasks.j<T> jVarA = kVar.a();
        final Handler handler = this.p;
        handler.getClass();
        jVarA.c(new Executor() { // from class: com.google.android.gms.common.api.internal.d1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, v1VarA);
    }

    public static g y(Context context) {
        g gVar;
        synchronized (t) {
            if (u == null) {
                u = new g(context.getApplicationContext(), com.google.android.gms.common.internal.g.d().getLooper(), com.google.android.gms.common.c.q());
            }
            gVar = u;
        }
        return gVar;
    }

    public final <O extends com.google.android.gms.common.api.a.d> com.google.android.gms.tasks.j<Void> A(com.google.android.gms.common.api.c<O> cVar, n<com.google.android.gms.common.api.a.b, ?> nVar, v<com.google.android.gms.common.api.a.b, ?> vVar, Runnable runnable) {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        m(kVar, nVar.e(), cVar);
        v2 v2Var = new v2(new a2(nVar, vVar, runnable), kVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(8, new z1(v2Var, this.k.get(), cVar)));
        return kVar.a();
    }

    public final <O extends com.google.android.gms.common.api.a.d> com.google.android.gms.tasks.j<Boolean> B(com.google.android.gms.common.api.c<O> cVar, j.a aVar, int i) {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        m(kVar, i, cVar);
        x2 x2Var = new x2(aVar, kVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(13, new z1(x2Var, this.k.get(), cVar)));
        return kVar.a();
    }

    public final <O extends com.google.android.gms.common.api.a.d> void G(com.google.android.gms.common.api.c<O> cVar, int i, d<? extends com.google.android.gms.common.api.h, com.google.android.gms.common.api.a.b> dVar) {
        u2 u2Var = new u2(i, dVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(4, new z1(u2Var, this.k.get(), cVar)));
    }

    public final <O extends com.google.android.gms.common.api.a.d, ResultT> void H(com.google.android.gms.common.api.c<O> cVar, int i, t<com.google.android.gms.common.api.a.b, ResultT> tVar, com.google.android.gms.tasks.k<ResultT> kVar, r rVar) {
        m(kVar, tVar.d(), cVar);
        w2 w2Var = new w2(i, tVar, kVar, rVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(4, new z1(w2Var, this.k.get(), cVar)));
    }

    final void I(MethodInvocation methodInvocation, int i, long j, int i2) {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(18, new w1(methodInvocation, i, j, i2)));
    }

    public final void J(ConnectionResult connectionResult, int i) {
        if (h(connectionResult, i)) {
            return;
        }
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public final void b() {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void c(com.google.android.gms.common.api.c<?> cVar) {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(7, cVar));
    }

    public final void d(a0 a0Var) {
        synchronized (t) {
            if (this.m != a0Var) {
                this.m = a0Var;
                this.n.clear();
            }
            this.n.addAll(a0Var.t());
        }
    }

    final void e(a0 a0Var) {
        synchronized (t) {
            if (this.m == a0Var) {
                this.m = null;
                this.n.clear();
            }
        }
    }

    final boolean g() {
        if (this.f4834d) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = com.google.android.gms.common.internal.q.b().a();
        if (rootTelemetryConfigurationA != null && !rootTelemetryConfigurationA.Y1()) {
            return false;
        }
        int iA = this.i.a(this.g, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean h(ConnectionResult connectionResult, int i) {
        return this.h.A(this.g, connectionResult, i);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        j1<?> j1Var = null;
        switch (i) {
            case 1:
                this.f4833c = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.p.removeMessages(12);
                for (b<?> bVar : this.l.keySet()) {
                    Handler handler = this.p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar), this.f4833c);
                }
                return true;
            case 2:
                b3 b3Var = (b3) message.obj;
                for (b<?> bVar2 : b3Var.a()) {
                    j1<?> j1Var2 = this.l.get(bVar2);
                    if (j1Var2 == null) {
                        b3Var.b(bVar2, new ConnectionResult(13), null);
                        break;
                    }
                    if (j1Var2.L()) {
                        b3Var.b(bVar2, ConnectionResult.j, j1Var2.s().o());
                    } else {
                        ConnectionResult connectionResultQ = j1Var2.q();
                        if (connectionResultQ != null) {
                            b3Var.b(bVar2, connectionResultQ, null);
                        } else {
                            j1Var2.G(b3Var);
                            j1Var2.B();
                        }
                    }
                }
                return true;
            case 3:
                for (j1<?> j1Var3 : this.l.values()) {
                    j1Var3.A();
                    j1Var3.B();
                }
                return true;
            case 4:
            case 8:
            case 13:
                z1 z1Var = (z1) message.obj;
                j1<?> j1VarJ = this.l.get(z1Var.f4964c.o());
                if (j1VarJ == null) {
                    j1VarJ = j(z1Var.f4964c);
                }
                if (!j1VarJ.M() || this.k.get() == z1Var.f4963b) {
                    j1VarJ.C(z1Var.f4962a);
                } else {
                    z1Var.f4962a.a(r);
                    j1VarJ.I();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                for (j1<?> j1Var4 : this.l.values()) {
                    if (j1Var4.o() == i2) {
                        j1Var = j1Var4;
                        break;
                    }
                }
                if (j1Var == null) {
                    StringBuilder sb = new StringBuilder(76);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                } else if (connectionResult.W1() == 13) {
                    String strG = this.h.g(connectionResult.W1());
                    String strX1 = connectionResult.X1();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strG).length() + 69 + String.valueOf(strX1).length());
                    sb2.append("Error resolution was canceled by the user, original error message: ");
                    sb2.append(strG);
                    sb2.append(": ");
                    sb2.append(strX1);
                    j1Var.d(new Status(17, sb2.toString()));
                } else {
                    j1Var.d(i(((j1) j1Var).h, connectionResult));
                }
                return true;
            case 6:
                if (this.g.getApplicationContext() instanceof Application) {
                    c.c((Application) this.g.getApplicationContext());
                    c.b().a(new e1(this));
                    if (!c.b().e(true)) {
                        this.f4833c = 300000L;
                    }
                }
                return true;
            case 7:
                j((com.google.android.gms.common.api.c) message.obj);
                return true;
            case 9:
                if (this.l.containsKey(message.obj)) {
                    this.l.get(message.obj).H();
                }
                return true;
            case 10:
                Iterator<b<?>> it = this.o.iterator();
                while (it.hasNext()) {
                    j1<?> j1VarRemove = this.l.remove(it.next());
                    if (j1VarRemove != null) {
                        j1VarRemove.I();
                    }
                }
                this.o.clear();
                return true;
            case 11:
                if (this.l.containsKey(message.obj)) {
                    this.l.get(message.obj).J();
                }
                return true;
            case 12:
                if (this.l.containsKey(message.obj)) {
                    this.l.get(message.obj).a();
                }
                return true;
            case 14:
                b0 b0Var = (b0) message.obj;
                b<?> bVarA = b0Var.a();
                if (this.l.containsKey(bVarA)) {
                    b0Var.b().c(Boolean.valueOf(this.l.get(bVarA).n(false)));
                } else {
                    b0Var.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                l1 l1Var = (l1) message.obj;
                if (this.l.containsKey(l1Var.f4867a)) {
                    j1.y(this.l.get(l1Var.f4867a), l1Var);
                }
                return true;
            case 16:
                l1 l1Var2 = (l1) message.obj;
                if (this.l.containsKey(l1Var2.f4867a)) {
                    j1.z(this.l.get(l1Var2.f4867a), l1Var2);
                }
                return true;
            case 17:
                l();
                return true;
            case 18:
                w1 w1Var = (w1) message.obj;
                if (w1Var.f4941c == 0) {
                    k().b(new TelemetryData(w1Var.f4940b, Arrays.asList(w1Var.f4939a)));
                } else {
                    TelemetryData telemetryData = this.f4835e;
                    if (telemetryData != null) {
                        List<MethodInvocation> listX1 = telemetryData.X1();
                        if (telemetryData.W1() != w1Var.f4940b || (listX1 != null && listX1.size() >= w1Var.f4942d)) {
                            this.p.removeMessages(17);
                            l();
                        } else {
                            this.f4835e.Y1(w1Var.f4939a);
                        }
                    }
                    if (this.f4835e == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(w1Var.f4939a);
                        this.f4835e = new TelemetryData(w1Var.f4940b, arrayList);
                        Handler handler2 = this.p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), w1Var.f4941c);
                    }
                }
                return true;
            case 19:
                this.f4834d = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }

    public final int n() {
        return this.j.getAndIncrement();
    }

    final j1 x(b<?> bVar) {
        return this.l.get(bVar);
    }
}

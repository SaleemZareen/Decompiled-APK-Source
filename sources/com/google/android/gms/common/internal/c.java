package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends IInterface> {
    private static final Feature[] C = new Feature[0];
    private volatile zzk A;
    protected AtomicInteger B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f5003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f5006f;
    s1 g;
    private final Context h;
    private final g i;
    private final com.google.android.gms.common.d j;
    final Handler k;
    private final Object l;
    private final Object m;
    private l n;
    protected InterfaceC0178c o;
    private IInterface p;
    private final ArrayList q;
    private g1 r;
    private int s;
    private final a t;
    private final b u;
    private final int v;
    private final String w;
    private volatile String x;
    private ConnectionResult y;
    private boolean z;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface a {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface b {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface InterfaceC0178c {
        void a(ConnectionResult connectionResult);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    protected class d implements InterfaceC0178c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.c.InterfaceC0178c
        public final void a(ConnectionResult connectionResult) {
            if (connectionResult.a2()) {
                c cVar = c.this;
                cVar.f(null, cVar.I());
            } else if (c.this.u != null) {
                c.this.u.onConnectionFailed(connectionResult);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected c(Context context, Looper looper, int i, a aVar, b bVar, String str) {
        g gVarC = g.c(context);
        com.google.android.gms.common.d dVarH = com.google.android.gms.common.d.h();
        p.k(aVar);
        p.k(bVar);
        this(context, looper, gVarC, dVarH, i, aVar, bVar, str);
    }

    static /* bridge */ /* synthetic */ void i0(c cVar, zzk zzkVar) {
        cVar.A = zzkVar;
        if (cVar.Y()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.i;
            q.b().c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.b2());
        }
    }

    static /* bridge */ /* synthetic */ void j0(c cVar, int i) {
        int i2;
        int i3;
        synchronized (cVar.l) {
            i2 = cVar.s;
        }
        if (i2 == 3) {
            cVar.z = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = cVar.k;
        handler.sendMessage(handler.obtainMessage(i3, cVar.B.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean m0(c cVar, int i, int i2, IInterface iInterface) {
        synchronized (cVar.l) {
            if (cVar.s != i) {
                return false;
            }
            cVar.o0(i2, iInterface);
            return true;
        }
    }

    static /* bridge */ /* synthetic */ boolean n0(c cVar) {
        if (cVar.z || TextUtils.isEmpty(cVar.K()) || TextUtils.isEmpty(cVar.H())) {
            return false;
        }
        try {
            Class.forName(cVar.K());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(int i, IInterface iInterface) {
        s1 s1Var;
        p.a((i == 4) == (iInterface != null));
        synchronized (this.l) {
            this.s = i;
            this.p = iInterface;
            if (i == 1) {
                g1 g1Var = this.r;
                if (g1Var != null) {
                    g gVar = this.i;
                    String strB = this.g.b();
                    p.k(strB);
                    gVar.g(strB, this.g.a(), 4225, g1Var, d0(), this.g.c());
                    this.r = null;
                }
            } else if (i == 2 || i == 3) {
                g1 g1Var2 = this.r;
                if (g1Var2 != null && (s1Var = this.g) != null) {
                    Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + s1Var.b() + " on " + s1Var.a());
                    g gVar2 = this.i;
                    String strB2 = this.g.b();
                    p.k(strB2);
                    gVar2.g(strB2, this.g.a(), 4225, g1Var2, d0(), this.g.c());
                    this.B.incrementAndGet();
                }
                g1 g1Var3 = new g1(this, this.B.get());
                this.r = g1Var3;
                s1 s1Var2 = (this.s != 3 || H() == null) ? new s1(M(), L(), false, 4225, O()) : new s1(E().getPackageName(), H(), true, 4225, false);
                this.g = s1Var2;
                if (s1Var2.c() && k() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.g.b())));
                }
                g gVar3 = this.i;
                String strB3 = this.g.b();
                p.k(strB3);
                if (!gVar3.h(new m1(strB3, this.g.a(), 4225, this.g.c()), g1Var3, d0(), C())) {
                    Log.w("GmsClient", "unable to connect to service: " + this.g.b() + " on " + this.g.a());
                    k0(16, null, this.B.get());
                }
            } else if (i == 4) {
                p.k(iInterface);
                Q(iInterface);
            }
        }
    }

    public Account A() {
        return null;
    }

    public Feature[] B() {
        return C;
    }

    protected Executor C() {
        return null;
    }

    public Bundle D() {
        return null;
    }

    public final Context E() {
        return this.h;
    }

    public int F() {
        return this.v;
    }

    protected Bundle G() {
        return new Bundle();
    }

    protected String H() {
        return null;
    }

    protected Set<Scope> I() {
        return Collections.emptySet();
    }

    public final T J() throws DeadObjectException {
        T t;
        synchronized (this.l) {
            if (this.s == 5) {
                throw new DeadObjectException();
            }
            x();
            t = (T) this.p;
            p.l(t, "Client is connected but service is null");
        }
        return t;
    }

    protected abstract String K();

    protected abstract String L();

    protected String M() {
        return "com.google.android.gms";
    }

    public ConnectionTelemetryConfiguration N() {
        zzk zzkVar = this.A;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.i;
    }

    protected boolean O() {
        return k() >= 211700000;
    }

    public boolean P() {
        return this.A != null;
    }

    protected void Q(T t) {
        this.f5003c = System.currentTimeMillis();
    }

    protected void R(ConnectionResult connectionResult) {
        this.f5004d = connectionResult.W1();
        this.f5005e = System.currentTimeMillis();
    }

    protected void S(int i) {
        this.f5001a = i;
        this.f5002b = System.currentTimeMillis();
    }

    protected void T(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new h1(this, i, iBinder, bundle)));
    }

    public boolean U() {
        return false;
    }

    public void V(String str) {
        this.x = str;
    }

    public void W(int i) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(6, this.B.get(), i));
    }

    protected void X(InterfaceC0178c interfaceC0178c, int i, PendingIntent pendingIntent) {
        p.l(interfaceC0178c, "Connection progress callbacks cannot be null.");
        this.o = interfaceC0178c;
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(3, this.B.get(), i, pendingIntent));
    }

    public boolean Y() {
        return false;
    }

    public boolean a() {
        boolean z;
        synchronized (this.l) {
            z = this.s == 4;
        }
        return z;
    }

    public void c(e eVar) {
        eVar.a();
    }

    public boolean d() {
        return false;
    }

    protected final String d0() {
        String str = this.w;
        return str == null ? this.h.getClass().getName() : str;
    }

    public void f(i iVar, Set<Scope> set) {
        Bundle bundleG = G();
        int i = this.v;
        String str = this.x;
        int i2 = com.google.android.gms.common.d.f4970a;
        Scope[] scopeArr = GetServiceRequest.t;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.u;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i, i2, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.i = this.h.getPackageName();
        getServiceRequest.l = bundleG;
        if (set != null) {
            getServiceRequest.k = (Scope[]) set.toArray(new Scope[0]);
        }
        if (u()) {
            Account accountA = A();
            if (accountA == null) {
                accountA = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.m = accountA;
            if (iVar != null) {
                getServiceRequest.j = iVar.asBinder();
            }
        } else if (U()) {
            getServiceRequest.m = A();
        }
        getServiceRequest.n = C;
        getServiceRequest.o = B();
        if (Y()) {
            getServiceRequest.r = true;
        }
        try {
            synchronized (this.m) {
                l lVar = this.n;
                if (lVar != null) {
                    lVar.x0(new f1(this, this.B.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            W(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            T(8, null, null, this.B.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            T(8, null, null, this.B.get());
        }
    }

    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        IInterface iInterface;
        l lVar;
        synchronized (this.l) {
            i = this.s;
            iInterface = this.p;
        }
        synchronized (this.m) {
            lVar = this.n;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i == 4) {
            printWriter.print("CONNECTED");
        } else if (i != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) K()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (lVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(lVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f5003c > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.f5003c;
            printWriterAppend.println(j + " " + simpleDateFormat.format(new Date(j)));
        }
        if (this.f5002b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.f5001a;
            if (i2 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i2 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i2 != 3) {
                printWriter.append((CharSequence) String.valueOf(i2));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.f5002b;
            printWriterAppend2.println(j2 + " " + simpleDateFormat.format(new Date(j2)));
        }
        if (this.f5005e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) com.google.android.gms.common.api.b.getStatusCodeString(this.f5004d));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.f5005e;
            printWriterAppend3.println(j3 + " " + simpleDateFormat.format(new Date(j3)));
        }
    }

    public void h(String str) {
        this.f5006f = str;
        s();
    }

    public boolean i() {
        return true;
    }

    public int k() {
        return com.google.android.gms.common.d.f4970a;
    }

    protected final void k0(int i, Bundle bundle, int i2) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new i1(this, i, null)));
    }

    public boolean l() {
        boolean z;
        synchronized (this.l) {
            int i = this.s;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public final Feature[] n() {
        zzk zzkVar = this.A;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.g;
    }

    public String o() {
        s1 s1Var;
        if (!a() || (s1Var = this.g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return s1Var.a();
    }

    public String q() {
        return this.f5006f;
    }

    public void r(InterfaceC0178c interfaceC0178c) {
        p.l(interfaceC0178c, "Connection progress callbacks cannot be null.");
        this.o = interfaceC0178c;
        o0(2, null);
    }

    public void s() {
        this.B.incrementAndGet();
        synchronized (this.q) {
            int size = this.q.size();
            for (int i = 0; i < size; i++) {
                ((e1) this.q.get(i)).d();
            }
            this.q.clear();
        }
        synchronized (this.m) {
            this.n = null;
        }
        o0(1, null);
    }

    public Intent t() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public boolean u() {
        return false;
    }

    public void w() {
        int iJ = this.j.j(this.h, k());
        if (iJ == 0) {
            r(new d());
        } else {
            o0(1, null);
            X(new d(), iJ, null);
        }
    }

    protected final void x() {
        if (!a()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract T y(IBinder iBinder);

    protected boolean z() {
        return false;
    }

    protected c(Context context, Looper looper, g gVar, com.google.android.gms.common.d dVar, int i, a aVar, b bVar, String str) {
        this.f5006f = null;
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList();
        this.s = 1;
        this.y = null;
        this.z = false;
        this.A = null;
        this.B = new AtomicInteger(0);
        p.l(context, "Context must not be null");
        this.h = context;
        p.l(looper, "Looper must not be null");
        p.l(gVar, "Supervisor must not be null");
        this.i = gVar;
        p.l(dVar, "API availability must not be null");
        this.j = dVar;
        this.k = new d1(this, looper);
        this.v = i;
        this.t = aVar;
        this.u = bVar;
        this.w = str;
    }
}

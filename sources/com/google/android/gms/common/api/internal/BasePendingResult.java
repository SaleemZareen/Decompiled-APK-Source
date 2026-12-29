package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.h> extends com.google.android.gms.common.api.e<R> {
    static final ThreadLocal<Boolean> p = new g3();
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a<R> f4791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final WeakReference<com.google.android.gms.common.api.d> f4792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CountDownLatch f4793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<com.google.android.gms.common.api.e.a> f4794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.gms.common.api.i<? super R> f4795f;
    private final AtomicReference<s2> g;
    private R h;
    private Status i;
    private volatile boolean j;
    private boolean k;
    private boolean l;
    private com.google.android.gms.common.internal.j m;

    @KeepName
    private i3 mResultGuardian;
    private volatile r2<R> n;
    private boolean o;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a<R extends com.google.android.gms.common.api.h> extends b.d.a.c.d.d.j {
        public a(Looper looper) {
            super(looper);
        }

        public final void a(com.google.android.gms.common.api.i<? super R> iVar, R r) {
            int i = BasePendingResult.q;
            com.google.android.gms.common.internal.p.k(iVar);
            sendMessage(obtainMessage(1, new Pair(iVar, r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                com.google.android.gms.common.api.i iVar = (com.google.android.gms.common.api.i) pair.first;
                com.google.android.gms.common.api.h hVar = (com.google.android.gms.common.api.h) pair.second;
                try {
                    iVar.i(hVar);
                    return;
                } catch (RuntimeException e2) {
                    BasePendingResult.p(hVar);
                    throw e2;
                }
            }
            if (i == 2) {
                ((BasePendingResult) message.obj).g(Status.n);
                return;
            }
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("BasePendingResult", sb.toString(), new Exception());
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f4790a = new Object();
        this.f4793d = new CountDownLatch(1);
        this.f4794e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f4791b = new a<>(Looper.getMainLooper());
        this.f4792c = new WeakReference<>(null);
    }

    private final R l() {
        R r;
        synchronized (this.f4790a) {
            com.google.android.gms.common.internal.p.o(!this.j, "Result has already been consumed.");
            com.google.android.gms.common.internal.p.o(i(), "Result is not ready.");
            r = this.h;
            this.h = null;
            this.f4795f = null;
            this.j = true;
        }
        s2 andSet = this.g.getAndSet(null);
        if (andSet != null) {
            andSet.f4912a.f4923a.remove(this);
        }
        com.google.android.gms.common.internal.p.k(r);
        return r;
    }

    private final void m(R r) {
        this.h = r;
        this.i = r.I0();
        h3 h3Var = null;
        this.m = null;
        this.f4793d.countDown();
        if (this.k) {
            this.f4795f = null;
        } else {
            com.google.android.gms.common.api.i<? super R> iVar = this.f4795f;
            if (iVar != null) {
                this.f4791b.removeMessages(2);
                this.f4791b.a(iVar, l());
            } else if (this.h instanceof com.google.android.gms.common.api.g) {
                this.mResultGuardian = new i3(this, h3Var);
            }
        }
        ArrayList<com.google.android.gms.common.api.e.a> arrayList = this.f4794e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a(this.i);
        }
        this.f4794e.clear();
    }

    public static void p(com.google.android.gms.common.api.h hVar) {
        if (hVar instanceof com.google.android.gms.common.api.g) {
            try {
                ((com.google.android.gms.common.api.g) hVar).b();
            } catch (RuntimeException e2) {
                String strValueOf = String.valueOf(hVar);
                String.valueOf(strValueOf).length();
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(strValueOf)), e2);
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final void b(com.google.android.gms.common.api.e.a aVar) {
        com.google.android.gms.common.internal.p.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f4790a) {
            if (i()) {
                aVar.a(this.i);
            } else {
                this.f4794e.add(aVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final R c(long j, TimeUnit timeUnit) {
        if (j > 0) {
            com.google.android.gms.common.internal.p.j("await must not be called on the UI thread when time is greater than zero.");
        }
        com.google.android.gms.common.internal.p.o(!this.j, "Result has already been consumed.");
        com.google.android.gms.common.internal.p.o(this.n == null, "Cannot await if then() has been called.");
        try {
            if (!this.f4793d.await(j, timeUnit)) {
                g(Status.n);
            }
        } catch (InterruptedException unused) {
            g(Status.l);
        }
        com.google.android.gms.common.internal.p.o(i(), "Result is not ready.");
        return (R) l();
    }

    @Override // com.google.android.gms.common.api.e
    public final void d(com.google.android.gms.common.api.i<? super R> iVar) {
        synchronized (this.f4790a) {
            try {
                if (iVar == null) {
                    this.f4795f = null;
                    return;
                }
                boolean z = true;
                com.google.android.gms.common.internal.p.o(!this.j, "Result has already been consumed.");
                if (this.n != null) {
                    z = false;
                }
                com.google.android.gms.common.internal.p.o(z, "Cannot set callbacks if then() has been called.");
                if (h()) {
                    return;
                }
                if (i()) {
                    this.f4791b.a(iVar, l());
                } else {
                    this.f4795f = iVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f4790a) {
            if (!this.k && !this.j) {
                com.google.android.gms.common.internal.j jVar = this.m;
                if (jVar != null) {
                    try {
                        jVar.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                p(this.h);
                this.k = true;
                m(f(Status.o));
            }
        }
    }

    protected abstract R f(Status status);

    @Deprecated
    public final void g(Status status) {
        synchronized (this.f4790a) {
            if (!i()) {
                k(f(status));
                this.l = true;
            }
        }
    }

    public final boolean h() {
        boolean z;
        synchronized (this.f4790a) {
            z = this.k;
        }
        return z;
    }

    public final boolean i() {
        return this.f4793d.getCount() == 0;
    }

    protected final void j(com.google.android.gms.common.internal.j jVar) {
        synchronized (this.f4790a) {
            this.m = jVar;
        }
    }

    public final void k(R r) {
        synchronized (this.f4790a) {
            if (this.l || this.k) {
                p(r);
                return;
            }
            i();
            com.google.android.gms.common.internal.p.o(!i(), "Results have already been set");
            com.google.android.gms.common.internal.p.o(!this.j, "Result has already been consumed");
            m(r);
        }
    }

    public final void o() {
        boolean z = true;
        if (!this.o && !p.get().booleanValue()) {
            z = false;
        }
        this.o = z;
    }

    public final boolean q() {
        boolean zH;
        synchronized (this.f4790a) {
            if (this.f4792c.get() == null || !this.o) {
                e();
            }
            zH = h();
        }
        return zH;
    }

    public final void r(s2 s2Var) {
        this.g.set(s2Var);
    }

    protected BasePendingResult(com.google.android.gms.common.api.d dVar) {
        this.f4790a = new Object();
        this.f4793d = new CountDownLatch(1);
        this.f4794e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f4791b = new a<>(dVar != null ? dVar.l() : Looper.getMainLooper());
        this.f4792c = new WeakReference<>(dVar);
    }
}

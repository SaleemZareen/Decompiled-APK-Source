package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotOnlyInitialized
    private final h0 f5037a;
    private final Handler h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.google.android.gms.common.api.d.b> f5038b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<com.google.android.gms.common.api.d.b> f5039c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<com.google.android.gms.common.api.d.c> f5040d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f5041e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f5042f = new AtomicInteger(0);
    private boolean g = false;
    private final Object i = new Object();

    public i0(Looper looper, h0 h0Var) {
        this.f5037a = h0Var;
        this.h = new b.d.a.c.d.d.j(looper, this);
    }

    public final void a() {
        this.f5041e = false;
        this.f5042f.incrementAndGet();
    }

    public final void b() {
        this.f5041e = true;
    }

    public final void c(ConnectionResult connectionResult) {
        p.e(this.h, "onConnectionFailure must only be called on the Handler thread");
        this.h.removeMessages(1);
        synchronized (this.i) {
            ArrayList arrayList = new ArrayList(this.f5040d);
            int i = this.f5042f.get();
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    com.google.android.gms.common.api.d.c cVar = (com.google.android.gms.common.api.d.c) it.next();
                    if (this.f5041e && this.f5042f.get() == i) {
                        if (this.f5040d.contains(cVar)) {
                            cVar.onConnectionFailed(connectionResult);
                        }
                    }
                    return;
                }
                return;
            }
        }
    }

    public final void d(Bundle bundle) {
        p.e(this.h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.i) {
            p.n(!this.g);
            this.h.removeMessages(1);
            this.g = true;
            p.n(this.f5039c.isEmpty());
            ArrayList<com.google.android.gms.common.api.d.b> arrayList = new ArrayList(this.f5038b);
            int i = this.f5042f.get();
            for (com.google.android.gms.common.api.d.b bVar : arrayList) {
                if (!this.f5041e || !this.f5037a.a() || this.f5042f.get() != i) {
                    break;
                    break;
                    break;
                } else if (!this.f5039c.contains(bVar)) {
                    bVar.onConnected(bundle);
                }
            }
            this.f5039c.clear();
            this.g = false;
        }
    }

    public final void e(int i) {
        p.e(this.h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.h.removeMessages(1);
        synchronized (this.i) {
            this.g = true;
            ArrayList<com.google.android.gms.common.api.d.b> arrayList = new ArrayList(this.f5038b);
            int i2 = this.f5042f.get();
            for (com.google.android.gms.common.api.d.b bVar : arrayList) {
                if (!this.f5041e || this.f5042f.get() != i2) {
                    break;
                    break;
                } else if (this.f5038b.contains(bVar)) {
                    bVar.onConnectionSuspended(i);
                }
            }
            this.f5039c.clear();
            this.g = false;
        }
    }

    public final void f(com.google.android.gms.common.api.d.b bVar) {
        p.k(bVar);
        synchronized (this.i) {
            if (this.f5038b.contains(bVar)) {
                String strValueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 62);
                sb.append("registerConnectionCallbacks(): listener ");
                sb.append(strValueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f5038b.add(bVar);
            }
        }
        if (this.f5037a.a()) {
            Handler handler = this.h;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    public final void g(com.google.android.gms.common.api.d.c cVar) {
        p.k(cVar);
        synchronized (this.i) {
            if (this.f5040d.contains(cVar)) {
                String strValueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(strValueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f5040d.add(cVar);
            }
        }
    }

    public final void h(com.google.android.gms.common.api.d.c cVar) {
        p.k(cVar);
        synchronized (this.i) {
            if (!this.f5040d.remove(cVar)) {
                String strValueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 57);
                sb.append("unregisterConnectionFailedListener(): listener ");
                sb.append(strValueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("GmsClientEvents", sb.toString(), new Exception());
            return false;
        }
        com.google.android.gms.common.api.d.b bVar = (com.google.android.gms.common.api.d.b) message.obj;
        synchronized (this.i) {
            if (this.f5041e && this.f5037a.a() && this.f5038b.contains(bVar)) {
                bVar.onConnected(null);
            }
        }
        return true;
    }
}

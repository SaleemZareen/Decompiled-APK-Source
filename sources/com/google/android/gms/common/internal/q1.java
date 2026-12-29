package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class q1 extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f5070f = new HashMap();
    private final Context g;
    private volatile Handler h;
    private final p1 i;
    private final com.google.android.gms.common.l.a j;
    private final long k;
    private final long l;
    private volatile Executor m;

    q1(Context context, Looper looper, Executor executor) {
        p1 p1Var = new p1(this, null);
        this.i = p1Var;
        this.g = context.getApplicationContext();
        this.h = new b.d.a.c.d.f.i(looper, p1Var);
        this.j = com.google.android.gms.common.l.a.b();
        this.k = 5000L;
        this.l = 300000L;
        this.m = executor;
    }

    @Override // com.google.android.gms.common.internal.g
    protected final void f(m1 m1Var, ServiceConnection serviceConnection, String str) {
        p.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5070f) {
            n1 n1Var = (n1) this.f5070f.get(m1Var);
            if (n1Var == null) {
                throw new IllegalStateException("Nonexistent connection status for service config: " + m1Var.toString());
            }
            if (!n1Var.h(serviceConnection)) {
                throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + m1Var.toString());
            }
            n1Var.f(serviceConnection, str);
            if (n1Var.i()) {
                this.h.sendMessageDelayed(this.h.obtainMessage(0, m1Var), this.k);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.g
    protected final boolean h(m1 m1Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        p.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5070f) {
            n1 n1Var = (n1) this.f5070f.get(m1Var);
            if (executor == null) {
                executor = this.m;
            }
            if (n1Var == null) {
                n1Var = new n1(this, m1Var);
                n1Var.d(serviceConnection, serviceConnection, str);
                n1Var.e(str, executor);
                this.f5070f.put(m1Var, n1Var);
            } else {
                this.h.removeMessages(0, m1Var);
                if (n1Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + m1Var.toString());
                }
                n1Var.d(serviceConnection, serviceConnection, str);
                int iA = n1Var.a();
                if (iA == 1) {
                    serviceConnection.onServiceConnected(n1Var.b(), n1Var.c());
                } else if (iA == 2) {
                    n1Var.e(str, executor);
                }
            }
            zJ = n1Var.j();
        }
        return zJ;
    }
}

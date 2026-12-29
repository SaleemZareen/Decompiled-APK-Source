package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class n1 implements ServiceConnection, r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5059a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5060b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f5062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m1 f5063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f5064f;
    final /* synthetic */ q1 g;

    public n1(q1 q1Var, m1 m1Var) {
        this.g = q1Var;
        this.f5063e = m1Var;
    }

    public final int a() {
        return this.f5060b;
    }

    public final ComponentName b() {
        return this.f5064f;
    }

    public final IBinder c() {
        return this.f5062d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f5059a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f5060b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (com.google.android.gms.common.util.m.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            q1 q1Var = this.g;
            boolean zD = q1Var.j.d(q1Var.g, str, this.f5063e.b(q1Var.g), this, 4225, executor);
            this.f5061c = zD;
            if (zD) {
                this.g.h.sendMessageDelayed(this.g.h.obtainMessage(1, this.f5063e), this.g.l);
            } else {
                this.f5060b = 2;
                try {
                    q1 q1Var2 = this.g;
                    q1Var2.j.c(q1Var2.g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f5059a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.g.h.removeMessages(1, this.f5063e);
        q1 q1Var = this.g;
        q1Var.j.c(q1Var.g, this);
        this.f5061c = false;
        this.f5060b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f5059a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f5059a.isEmpty();
    }

    public final boolean j() {
        return this.f5061c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f5070f) {
            this.g.h.removeMessages(1, this.f5063e);
            this.f5062d = iBinder;
            this.f5064f = componentName;
            Iterator it = this.f5059a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.f5060b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f5070f) {
            this.g.h.removeMessages(1, this.f5063e);
            this.f5062d = null;
            this.f5064f = componentName;
            Iterator it = this.f5059a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.f5060b = 2;
        }
    }
}

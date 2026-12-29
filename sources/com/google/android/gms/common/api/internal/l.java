package com.google.android.gms.common.api.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements com.google.android.gms.common.api.a.f, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f4863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f4864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f4865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f4866f;
    private final m g;
    private IBinder h;
    private boolean i;
    private String j;

    private final void y() {
        if (Thread.currentThread() != this.f4866f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    private final void z(String str) {
        String.valueOf(String.valueOf(this.h)).length();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean a() {
        y();
        return this.h != null;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void c(com.google.android.gms.common.internal.c.e eVar) {
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean d() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final Set<Scope> e() {
        return Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void f(com.google.android.gms.common.internal.i iVar, Set<Scope> set) {
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void h(String str) {
        y();
        this.j = str;
        s();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean i() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final int k() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean l() {
        y();
        return this.i;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final Feature[] n() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.api.a.f
    public final String o() {
        String str = this.f4861a;
        if (str != null) {
            return str;
        }
        com.google.android.gms.common.internal.p.k(this.f4863c);
        return this.f4863c.getPackageName();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.f4866f.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f4957f.w(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f4866f.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.x1
            @Override // java.lang.Runnable
            public final void run() {
                this.f4953f.v();
            }
        });
    }

    @Override // com.google.android.gms.common.api.a.f
    public final String q() {
        return this.j;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void r(com.google.android.gms.common.internal.c.InterfaceC0178c interfaceC0178c) {
        y();
        z("Connect started.");
        if (a()) {
            try {
                h("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f4863c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f4861a).setAction(this.f4862b);
            }
            boolean zBindService = this.f4864d.bindService(intent, this, com.google.android.gms.common.internal.g.b());
            this.i = zBindService;
            if (!zBindService) {
                this.h = null;
                this.g.onConnectionFailed(new ConnectionResult(16));
            }
            z("Finished connect.");
        } catch (SecurityException e2) {
            this.i = false;
            this.h = null;
            throw e2;
        }
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void s() {
        y();
        z("Disconnect called.");
        try {
            this.f4864d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.i = false;
        this.h = null;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final Intent t() {
        return new Intent();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean u() {
        return false;
    }

    final /* synthetic */ void v() {
        this.i = false;
        this.h = null;
        z("Disconnected.");
        this.f4865e.onConnectionSuspended(1);
    }

    final /* synthetic */ void w(IBinder iBinder) {
        this.i = false;
        this.h = iBinder;
        z("Connected.");
        this.f4865e.onConnected(new Bundle());
    }

    public final void x(String str) {
    }
}

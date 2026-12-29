package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class f8 implements ServiceConnection, com.google.android.gms.common.internal.c.a, com.google.android.gms.common.internal.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f6852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile g3 f6853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ g8 f6854c;

    protected f8(g8 g8Var) {
        this.f6854c = g8Var;
    }

    static /* synthetic */ boolean d(f8 f8Var, boolean z) {
        f8Var.f6852a = false;
        return false;
    }

    public final void a(Intent intent) {
        this.f6854c.h();
        Context contextF = this.f6854c.f6902a.f();
        com.google.android.gms.common.l.a aVarB = com.google.android.gms.common.l.a.b();
        synchronized (this) {
            if (this.f6852a) {
                this.f6854c.f6902a.a().w().a("Connection attempt already in progress");
                return;
            }
            this.f6854c.f6902a.a().w().a("Using local app measurement service");
            this.f6852a = true;
            aVarB.a(contextF, intent, this.f6854c.f6873c, 129);
        }
    }

    public final void b() {
        if (this.f6853b != null && (this.f6853b.a() || this.f6853b.l())) {
            this.f6853b.s();
        }
        this.f6853b = null;
    }

    public final void c() {
        this.f6854c.h();
        Context contextF = this.f6854c.f6902a.f();
        synchronized (this) {
            if (this.f6852a) {
                this.f6854c.f6902a.a().w().a("Connection attempt already in progress");
                return;
            }
            if (this.f6853b != null && (this.f6853b.l() || this.f6853b.a())) {
                this.f6854c.f6902a.a().w().a("Already awaiting connection attempt");
                return;
            }
            this.f6853b = new g3(contextF, Looper.getMainLooper(), this, this);
            this.f6854c.f6902a.a().w().a("Connecting to remote service");
            this.f6852a = true;
            com.google.android.gms.common.internal.p.k(this.f6853b);
            this.f6853b.w();
        }
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void onConnected(Bundle bundle) {
        com.google.android.gms.common.internal.p.f("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                com.google.android.gms.common.internal.p.k(this.f6853b);
                this.f6854c.f6902a.d().r(new b8(this, this.f6853b.J()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f6853b = null;
                this.f6852a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.c.b
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.p.f("MeasurementServiceConnection.onConnectionFailed");
        k3 k3VarB = this.f6854c.f6902a.B();
        if (k3VarB != null) {
            k3VarB.r().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f6852a = false;
            this.f6853b = null;
        }
        this.f6854c.f6902a.d().r(new d8(this));
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void onConnectionSuspended(int i) {
        com.google.android.gms.common.internal.p.f("MeasurementServiceConnection.onConnectionSuspended");
        this.f6854c.f6902a.a().v().a("Service connection suspended");
        this.f6854c.f6902a.d().r(new c8(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.common.internal.p.f("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f6852a = false;
                this.f6854c.f6902a.a().o().a("Service connected with null binder");
                return;
            }
            a3 y2Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    y2Var = iInterfaceQueryLocalInterface instanceof a3 ? (a3) iInterfaceQueryLocalInterface : new y2(iBinder);
                    this.f6854c.f6902a.a().w().a("Bound to IMeasurementService interface");
                } else {
                    this.f6854c.f6902a.a().o().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f6854c.f6902a.a().o().a("Service connect failed to get IMeasurementService");
            }
            if (y2Var == null) {
                this.f6852a = false;
                try {
                    com.google.android.gms.common.l.a.b().c(this.f6854c.f6902a.f(), this.f6854c.f6873c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f6854c.f6902a.d().r(new z7(this, y2Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.p.f("MeasurementServiceConnection.onServiceDisconnected");
        this.f6854c.f6902a.a().v().a("Service disconnected");
        this.f6854c.f6902a.d().r(new a8(this, componentName));
    }
}

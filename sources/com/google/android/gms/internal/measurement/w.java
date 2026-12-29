package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
abstract class w implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f6494f;
    final long g;
    final boolean h;
    final /* synthetic */ g0 i;

    w(g0 g0Var, boolean z) {
        this.i = g0Var;
        this.f6494f = g0Var.f6322b.a();
        this.g = g0Var.f6322b.b();
        this.h = z;
    }

    abstract void a() throws RemoteException;

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.i.g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e2) {
            this.i.q(e2, false, this.h);
            b();
        }
    }
}

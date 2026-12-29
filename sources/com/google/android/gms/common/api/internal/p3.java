package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class p3 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f4898a;

    /* synthetic */ p3(w wVar, o3 o3Var) {
        this.f4898a = wVar;
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void a(Bundle bundle) {
        this.f4898a.r.lock();
        try {
            this.f4898a.p = ConnectionResult.j;
            w.y(this.f4898a);
        } finally {
            this.f4898a.r.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void b(int i, boolean z) {
        Lock lock;
        this.f4898a.r.lock();
        try {
            w wVar = this.f4898a;
            if (wVar.q) {
                wVar.q = false;
                w.w(this.f4898a, i, z);
                lock = this.f4898a.r;
            } else {
                wVar.q = true;
                this.f4898a.i.onConnectionSuspended(i);
                lock = this.f4898a.r;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.f4898a.r.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void c(ConnectionResult connectionResult) {
        this.f4898a.r.lock();
        try {
            this.f4898a.p = connectionResult;
            w.y(this.f4898a);
        } finally {
            this.f4898a.r.unlock();
        }
    }
}

package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class n3 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f4885a;

    /* synthetic */ n3(w wVar, m3 m3Var) {
        this.f4885a = wVar;
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void a(Bundle bundle) {
        this.f4885a.r.lock();
        try {
            w.x(this.f4885a, bundle);
            this.f4885a.o = ConnectionResult.j;
            w.y(this.f4885a);
        } finally {
            this.f4885a.r.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void b(int i, boolean z) {
        Lock lock;
        this.f4885a.r.lock();
        try {
            w wVar = this.f4885a;
            if (wVar.q || wVar.p == null || !wVar.p.a2()) {
                this.f4885a.q = false;
                w.w(this.f4885a, i, z);
                lock = this.f4885a.r;
            } else {
                this.f4885a.q = true;
                this.f4885a.j.onConnectionSuspended(i);
                lock = this.f4885a.r;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.f4885a.r.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void c(ConnectionResult connectionResult) {
        this.f4885a.r.lock();
        try {
            this.f4885a.o = connectionResult;
            w.y(this.f4885a);
        } finally {
            this.f4885a.r.unlock();
        }
    }
}

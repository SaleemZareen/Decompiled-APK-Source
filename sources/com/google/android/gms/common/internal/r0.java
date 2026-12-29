package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class r0 extends e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f5074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ c f5075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected r0(c cVar, int i, Bundle bundle) {
        super(cVar, Boolean.TRUE);
        this.f5075f = cVar;
        this.f5073d = i;
        this.f5074e = bundle;
    }

    @Override // com.google.android.gms.common.internal.e1
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f5073d != 0) {
            this.f5075f.o0(1, null);
            Bundle bundle = this.f5074e;
            f(new ConnectionResult(this.f5073d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f5075f.o0(1, null);
            f(new ConnectionResult(8, null));
        }
    }

    @Override // com.google.android.gms.common.internal.e1
    protected final void b() {
    }

    protected abstract void f(ConnectionResult connectionResult);

    protected abstract boolean g();
}

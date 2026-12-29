package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
final class i extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f4655f;

    i(j jVar) {
        this.f4655f = jVar;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.d, com.google.android.gms.auth.api.signin.internal.s
    public final void O(Status status) throws RemoteException {
        this.f4655f.k(status);
    }
}

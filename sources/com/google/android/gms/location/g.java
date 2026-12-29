package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.location.zzaa;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class g extends com.google.android.gms.internal.location.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f6710f;

    g(a aVar, com.google.android.gms.tasks.k kVar) {
        this.f6710f = kVar;
    }

    @Override // com.google.android.gms.internal.location.e
    public final void M1(zzaa zzaaVar) throws RemoteException {
        Status statusI0 = zzaaVar.I0();
        if (statusI0 == null) {
            this.f6710f.d(new ApiException(new Status(8, "Got null status from location service")));
        } else if (statusI0.X1() == 0) {
            this.f6710f.c(Boolean.TRUE);
        } else {
            this.f6710f.d(com.google.android.gms.common.internal.b.a(statusI0));
        }
    }

    @Override // com.google.android.gms.internal.location.e
    public final void zzc() {
    }
}

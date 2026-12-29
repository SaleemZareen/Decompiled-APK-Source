package com.google.android.gms.location;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class f extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.internal.j f6708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f6709c;

    f(a aVar, com.google.android.gms.common.api.internal.j jVar) {
        this.f6709c = aVar;
        this.f6708b = jVar;
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final /* bridge */ /* synthetic */ void a(com.google.android.gms.internal.location.o oVar, com.google.android.gms.tasks.k<Boolean> kVar) throws RemoteException {
        com.google.android.gms.internal.location.o oVar2 = oVar;
        com.google.android.gms.tasks.k<Boolean> kVar2 = kVar;
        if (b()) {
            g gVar = new g(this.f6709c, kVar2);
            try {
                com.google.android.gms.common.api.internal.j.a<b> aVarB = this.f6708b.b();
                if (aVarB != null) {
                    oVar2.u0(aVarB, gVar);
                }
            } catch (RuntimeException e2) {
                kVar2.d(e2);
            }
        }
    }
}

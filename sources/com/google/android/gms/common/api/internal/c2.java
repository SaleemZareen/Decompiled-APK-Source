package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class c2 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ o.a f4817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c2(o.a aVar, j jVar, Feature[] featureArr, boolean z, int i) {
        super(jVar, featureArr, z, i);
        this.f4817e = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.n
    protected final void d(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.k<Void> kVar) throws RemoteException {
        this.f4817e.f4889a.a(bVar, kVar);
    }
}

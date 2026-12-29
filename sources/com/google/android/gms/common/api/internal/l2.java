package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class l2 extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ t.a f4869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l2(t.a aVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        this.f4869d = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.t
    protected final void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.k kVar) throws RemoteException {
        this.f4869d.f4917a.a(bVar, kVar);
    }
}

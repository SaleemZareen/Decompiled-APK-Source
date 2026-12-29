package com.google.android.gms.common.api.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class d2 extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o.a f4822b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d2(o.a aVar, j.a aVar2) {
        super(aVar2);
        this.f4822b = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.v
    protected final void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.k<Boolean> kVar) throws RemoteException {
        this.f4822b.f4890b.a(bVar, kVar);
    }
}

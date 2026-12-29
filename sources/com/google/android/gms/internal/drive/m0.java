package com.google.android.gms.internal.drive;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class m0 extends r {
    private final /* synthetic */ l0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m0(l0 l0Var, com.google.android.gms.common.api.d dVar) {
        super(dVar);
        this.t = l0Var;
    }

    @Override // com.google.android.gms.common.api.internal.d
    protected final /* synthetic */ void s(com.google.android.gms.common.api.a.b bVar) throws RemoteException {
        ((r0) ((s) bVar).J()).D0(new zzhb(this.t.f5622a), new s1(this));
    }
}

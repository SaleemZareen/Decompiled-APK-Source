package com.google.android.gms.internal.drive;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends m4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.e<Status> f5657f;

    public s1(com.google.android.gms.common.api.internal.e<Status> eVar) {
        this.f5657f = eVar;
    }

    @Override // com.google.android.gms.internal.drive.t0
    public final void q(Status status) throws RemoteException {
        this.f5657f.a(status);
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void t1() throws RemoteException {
        this.f5657f.a(Status.k);
    }
}

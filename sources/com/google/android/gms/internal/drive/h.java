package com.google.android.gms.internal.drive;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;

/* JADX INFO: loaded from: classes.dex */
final class h extends m4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.e<DriveApi.DriveContentsResult> f5587f;

    h(com.google.android.gms.common.api.internal.e<DriveApi.DriveContentsResult> eVar) {
        this.f5587f = eVar;
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void I1(zzfh zzfhVar) throws RemoteException {
        this.f5587f.a(new i(Status.k, new u(zzfhVar.f5712f)));
    }

    @Override // com.google.android.gms.internal.drive.t0
    public final void q(Status status) throws RemoteException {
        this.f5587f.a(new i(status, null));
    }
}

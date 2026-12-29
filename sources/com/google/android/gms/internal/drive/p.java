package com.google.android.gms.internal.drive;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.MetadataBuffer;

/* JADX INFO: loaded from: classes.dex */
final class p extends m4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.e<DriveApi.MetadataBufferResult> f5642f;

    p(com.google.android.gms.common.api.internal.e<DriveApi.MetadataBufferResult> eVar) {
        this.f5642f = eVar;
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void I(zzft zzftVar) throws RemoteException {
        this.f5642f.a(new n(Status.k, new MetadataBuffer(zzftVar.g), zzftVar.h));
    }

    @Override // com.google.android.gms.internal.drive.t0
    public final void q(Status status) throws RemoteException {
        this.f5642f.a(new n(status, null, false));
    }
}

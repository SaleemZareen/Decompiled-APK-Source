package com.google.android.gms.internal.drive;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveFolder;

/* JADX INFO: loaded from: classes.dex */
final class e0 extends m4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.e<DriveFolder.DriveFileResult> f5579f;

    public e0(com.google.android.gms.common.api.internal.e<DriveFolder.DriveFileResult> eVar) {
        this.f5579f = eVar;
    }

    @Override // com.google.android.gms.internal.drive.t0
    public final void q(Status status) throws RemoteException {
        this.f5579f.a(new g0(status, null));
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void q1(zzfn zzfnVar) throws RemoteException {
        this.f5579f.a(new g0(Status.k, new x(zzfnVar.f5715f)));
    }
}

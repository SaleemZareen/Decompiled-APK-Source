package com.google.android.gms.internal.drive;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveFolder;

/* JADX INFO: loaded from: classes.dex */
final class f0 extends m4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.e<DriveFolder.DriveFolderResult> f5581f;

    public f0(com.google.android.gms.common.api.internal.e<DriveFolder.DriveFolderResult> eVar) {
        this.f5581f = eVar;
    }

    @Override // com.google.android.gms.internal.drive.t0
    public final void q(Status status) throws RemoteException {
        this.f5581f.a(new i0(status, null));
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void q1(zzfn zzfnVar) throws RemoteException {
        this.f5581f.a(new i0(Status.k, new b0(zzfnVar.f5715f)));
    }
}

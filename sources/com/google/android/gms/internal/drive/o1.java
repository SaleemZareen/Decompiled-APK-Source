package com.google.android.gms.internal.drive;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes.dex */
final class o1 extends m4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.e<DriveApi.DriveContentsResult> f5633f;
    private final DriveFile.DownloadProgressListener g;

    o1(com.google.android.gms.common.api.internal.e<DriveApi.DriveContentsResult> eVar, DriveFile.DownloadProgressListener downloadProgressListener) {
        this.f5633f = eVar;
        this.g = downloadProgressListener;
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void I1(zzfh zzfhVar) throws RemoteException {
        this.f5633f.a(new i(zzfhVar.g ? new Status(-1) : Status.k, new u(zzfhVar.f5712f)));
    }

    @Override // com.google.android.gms.internal.drive.m4, com.google.android.gms.internal.drive.t0
    public final void b0(zzfl zzflVar) throws RemoteException {
        DriveFile.DownloadProgressListener downloadProgressListener = this.g;
        if (downloadProgressListener != null) {
            downloadProgressListener.a(zzflVar.f5714f, zzflVar.g);
        }
    }

    @Override // com.google.android.gms.internal.drive.t0
    public final void q(Status status) throws RemoteException {
        this.f5633f.a(new i(status, null));
    }
}

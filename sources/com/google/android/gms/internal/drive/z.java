package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes.dex */
final class z implements DriveFile.DownloadProgressListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.j<DriveFile.DownloadProgressListener> f5700a;

    public z(com.google.android.gms.common.api.internal.j<DriveFile.DownloadProgressListener> jVar) {
        this.f5700a = jVar;
    }

    @Override // com.google.android.gms.drive.DriveFile.DownloadProgressListener
    public final void a(long j, long j2) {
        this.f5700a.c(new a0(this, j, j2));
    }
}

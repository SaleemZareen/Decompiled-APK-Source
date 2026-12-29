package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes.dex */
final class a0 implements com.google.android.gms.common.api.internal.j.b<DriveFile.DownloadProgressListener> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ long f5566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ long f5567b;

    a0(z zVar, long j, long j2) {
        this.f5566a = j;
        this.f5567b = j2;
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final /* synthetic */ void a(DriveFile.DownloadProgressListener downloadProgressListener) {
        downloadProgressListener.a(this.f5566a, this.f5567b);
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final void b() {
    }
}

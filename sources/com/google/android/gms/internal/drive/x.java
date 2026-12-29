package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes.dex */
public final class x extends l0 implements DriveFile {
    public x(DriveId driveId) {
        super(driveId);
    }

    @Override // com.google.android.gms.drive.DriveFile
    public final com.google.android.gms.common.api.e<DriveApi.DriveContentsResult> e(com.google.android.gms.common.api.d dVar, int i, DriveFile.DownloadProgressListener downloadProgressListener) {
        if (i == 268435456 || i == 536870912 || i == 805306368) {
            return dVar.g(new y(this, dVar, i, downloadProgressListener == null ? null : new z(dVar.q(downloadProgressListener))));
        }
        throw new IllegalArgumentException("Invalid mode provided.");
    }
}

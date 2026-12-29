package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveFolder;

/* JADX INFO: loaded from: classes.dex */
final class g0 implements DriveFolder.DriveFileResult {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f5584f;
    private final DriveFile g;

    public g0(Status status, DriveFile driveFile) {
        this.f5584f = status;
        this.g = driveFile;
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.f5584f;
    }
}

package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveFolder;

/* JADX INFO: loaded from: classes.dex */
final class i0 implements DriveFolder.DriveFolderResult {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f5596f;
    private final DriveFolder g;

    public i0(Status status, DriveFolder driveFolder) {
        this.f5596f = status;
        this.g = driveFolder;
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.f5596f;
    }

    @Override // com.google.android.gms.drive.DriveFolder.DriveFolderResult
    public final DriveFolder g0() {
        return this.g;
    }
}

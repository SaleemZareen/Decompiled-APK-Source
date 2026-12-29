package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes.dex */
final class l implements DriveApi.DriveIdResult {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f5621f;
    private final DriveId g;

    public l(Status status, DriveId driveId) {
        this.f5621f = status;
        this.g = driveId;
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.f5621f;
    }

    @Override // com.google.android.gms.drive.DriveApi.DriveIdResult
    public final DriveId d() {
        return this.g;
    }
}

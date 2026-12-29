package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveContents;

/* JADX INFO: loaded from: classes.dex */
final class i implements com.google.android.gms.common.api.g, DriveApi.DriveContentsResult {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f5595f;
    private final DriveContents g;

    public i(Status status, DriveContents driveContents) {
        this.f5595f = status;
        this.g = driveContents;
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.f5595f;
    }

    @Override // com.google.android.gms.common.api.g
    public final void b() {
        DriveContents driveContents = this.g;
        if (driveContents != null) {
            driveContents.b();
        }
    }

    @Override // com.google.android.gms.drive.DriveApi.DriveContentsResult
    public final DriveContents d1() {
        return this.g;
    }
}

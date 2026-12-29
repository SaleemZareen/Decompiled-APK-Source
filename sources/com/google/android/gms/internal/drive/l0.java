package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.DriveResource;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements DriveResource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final DriveId f5622a;

    public l0(DriveId driveId) {
        this.f5622a = driveId;
    }

    @Override // com.google.android.gms.drive.DriveResource
    public com.google.android.gms.common.api.e<Status> a(com.google.android.gms.common.api.d dVar) {
        return dVar.h(new m0(this, dVar));
    }

    @Override // com.google.android.gms.drive.DriveResource
    public DriveId d() {
        return this.f5622a;
    }
}

package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.MetadataBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class n implements DriveApi.MetadataBufferResult {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Status f5628f;
    private final MetadataBuffer g;

    public n(Status status, MetadataBuffer metadataBuffer, boolean z) {
        this.f5628f = status;
        this.g = metadataBuffer;
    }

    @Override // com.google.android.gms.common.api.h
    public final Status I0() {
        return this.f5628f;
    }

    @Override // com.google.android.gms.common.api.g
    public final void b() {
        MetadataBuffer metadataBuffer = this.g;
        if (metadataBuffer != null) {
            metadataBuffer.b();
        }
    }

    @Override // com.google.android.gms.drive.DriveApi.MetadataBufferResult
    public final MetadataBuffer g1() {
        return this.g;
    }
}

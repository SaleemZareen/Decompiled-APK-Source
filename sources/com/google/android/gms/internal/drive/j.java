package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;

/* JADX INFO: loaded from: classes.dex */
abstract class j extends q<DriveApi.DriveContentsResult> {
    j(com.google.android.gms.common.api.d dVar) {
        super(dVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public /* synthetic */ com.google.android.gms.common.api.h f(Status status) {
        return new i(status, null);
    }
}

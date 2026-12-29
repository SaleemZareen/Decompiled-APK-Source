package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
final class v implements com.google.android.gms.common.api.i<Status> {
    v(u uVar) {
    }

    @Override // com.google.android.gms.common.api.i
    public final /* synthetic */ void i(com.google.android.gms.common.api.h hVar) {
        Status status = (Status) hVar;
        if (status.a2()) {
            return;
        }
        u.f5670e.d("DriveContentsImpl", "Error discarding contents, status: %s", status);
    }
}

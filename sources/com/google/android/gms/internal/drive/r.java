package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends q<Status> {
    public r(com.google.android.gms.common.api.d dVar) {
        super(dVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected /* synthetic */ com.google.android.gms.common.api.h f(Status status) {
        return status;
    }
}

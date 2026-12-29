package com.google.android.gms.common.api;

import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o<R extends h> extends BasePendingResult<R> {
    private final R r;

    public o(d dVar, R r) {
        super(dVar);
        this.r = r;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final R f(Status status) {
        return this.r;
    }
}

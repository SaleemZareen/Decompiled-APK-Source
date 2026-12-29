package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class n2 implements com.google.android.gms.tasks.c<Boolean, Void> {
    n2() {
    }

    @Override // com.google.android.gms.tasks.c
    public final /* bridge */ /* synthetic */ Void then(com.google.android.gms.tasks.j<Boolean> jVar) throws Exception {
        if (jVar.o().booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}

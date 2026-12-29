package com.google.android.gms.internal.auth;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class h5 extends c5 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f5278f;

    h5(b bVar, com.google.android.gms.tasks.k kVar) {
        this.f5278f = kVar;
    }

    @Override // com.google.android.gms.internal.auth.d5
    public final void p1(Status status, Bundle bundle) {
        b.y(status, bundle, this.f5278f);
    }
}

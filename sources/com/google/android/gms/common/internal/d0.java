package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class d0 extends e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Intent f5020f;
    final /* synthetic */ com.google.android.gms.common.api.internal.i g;

    d0(Intent intent, com.google.android.gms.common.api.internal.i iVar, int i) {
        this.f5020f = intent;
        this.g = iVar;
    }

    @Override // com.google.android.gms.common.internal.e0
    public final void a() {
        Intent intent = this.f5020f;
        if (intent != null) {
            this.g.startActivityForResult(intent, 2);
        }
    }
}
